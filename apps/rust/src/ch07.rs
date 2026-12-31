use std::sync::LazyLock;

// #region page
pub struct BookPage<F> {
    pub title: String,
    pub recommendations: LazyLock<Vec<String>, F>,
}

pub fn book_page<F: FnOnce() -> Vec<String>>(title: &str, load: F) -> BookPage<F> {
    BookPage {
        title: title.to_string(),
        recommendations: LazyLock::new(load),
    }
}
// #endregion

// #region ship
pub fn can_ship(in_stock: impl FnOnce() -> bool, deliverable: impl FnOnce() -> bool) -> bool {
    in_stock() && deliverable()
}
// #endregion

// #region deliveries
pub fn deliveries(first: u32, interval: usize) -> impl Iterator<Item = u32> + Clone {
    (first..).step_by(interval)
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;
    use std::cell::Cell;

    #[test]
    fn おすすめは見るまで準備しない() {
        // #region page-use
        let loaded = Cell::new(0);
        let page = book_page("ラムダの森", || {
            loaded.set(loaded.get() + 1);
            vec!["再帰の庭".to_string()]
        });

        assert_eq!(page.title, "ラムダの森");
        assert_eq!(loaded.get(), 0);

        assert_eq!(*page.recommendations, ["再帰の庭"]);
        assert_eq!(*page.recommendations, ["再帰の庭"]);
        assert_eq!(loaded.get(), 1);
        // #endregion
    }

    #[test]
    fn 在庫がなければ配送先を照会しない() {
        // #region ship-use
        assert!(!can_ship(|| false, || panic!("配送先を照会した")));
        // #endregion
        assert!(can_ship(|| true, || true));
    }

    #[test]
    fn 無限に続く配本日から必要な分だけ取り出す() {
        // #region deliveries-use
        let days = deliveries(1, 14);

        assert_eq!(days.clone().take(3).collect::<Vec<_>>(), [1, 15, 29]);
        assert_eq!(days.take_while(|day| *day <= 60).count(), 5);
        // #endregion
    }
}
