use std::thread;

// #region quote
#[derive(Clone, Debug, PartialEq)]
pub struct Quote {
    pub store: String,
    pub total: u32,
    pub in_stock: bool,
}
// #endregion

// #region cheapest
pub fn pick(quotes: impl IntoIterator<Item = Quote>) -> Option<Quote> {
    quotes
        .into_iter()
        .filter(|quote| quote.in_stock)
        .min_by_key(|quote| quote.total)
}

pub fn cheapest(stores: &[&str], inquire: impl Fn(&str) -> Quote) -> Option<Quote> {
    pick(stores.iter().map(|store| inquire(store)))
}
// #endregion

// #region concurrent
pub fn cheapest_concurrently(
    stores: &[&str],
    inquire: impl Fn(&str) -> Quote + Sync,
) -> Option<Quote> {
    thread::scope(|scope| {
        let inquiries: Vec<_> = stores
            .iter()
            .map(|store| scope.spawn(|| inquire(store)))
            .collect();
        pick(
            inquiries
                .into_iter()
                .map(|inquiry| inquiry.join().expect("照会に失敗しました")),
        )
    })
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;
    use std::sync::{Condvar, Mutex};
    use std::time::Duration;

    // #region quotes
    const STORES: [&str; 3] = ["駅前店", "港町店", "丘の上店"];

    fn quote(store: &str) -> Quote {
        let (total, in_stock) = match store {
            "駅前店" => (2800, true),
            "港町店" => (2650, true),
            _ => (2300, false),
        };
        Quote {
            store: store.to_string(),
            total,
            in_stock,
        }
    }
    // #endregion

    #[test]
    fn 在庫のある店から最も安い店を選ぶ() {
        // #region cheapest-use
        assert_eq!(cheapest(&STORES, quote), Some(quote("港町店")));
        // #endregion
        assert_eq!(cheapest(&["丘の上店"], quote), None);
    }

    #[test]
    fn すべての店への照会を同時に進める() {
        // #region concurrent-use
        let started = Mutex::new(0);
        let all_started = Condvar::new();

        let best = cheapest_concurrently(&STORES, |store| {
            let mut count = started.lock().unwrap();
            *count += 1;
            all_started.notify_all();
            let (_guard, waited) = all_started
                .wait_timeout_while(count, Duration::from_secs(10), |count| {
                    *count < STORES.len()
                })
                .unwrap();
            assert!(!waited.timed_out(), "同時に始まりませんでした");
            quote(store)
        });

        assert_eq!(best, Some(quote("港町店")));
        // #endregion
    }
}
