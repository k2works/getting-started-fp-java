use std::collections::BTreeMap;
use std::iter;

// #region data
pub struct Item {
    pub title: &'static str,
    pub price: u32,
}

pub struct Sale {
    pub store: &'static str,
    pub amount: u32,
}
// #endregion

// #region weeks
pub fn weeks_until(budget: u32, price: u32) -> usize {
    iter::successors(Some(price), |current| Some(current * 90 / 100))
        .take_while(|current| *current > budget)
        .count()
}
// #endregion

// #region totals
pub fn totals_by_store(sales: &[Sale]) -> BTreeMap<&str, u32> {
    sales.iter().fold(BTreeMap::new(), |mut totals, sale| {
        *totals.entry(sale.store).or_default() += sale.amount;
        totals
    })
}
// #endregion

// #region pairs
pub fn pairs(items: &[Item], amount: u32) -> Vec<(&str, &str)> {
    items
        .iter()
        .enumerate()
        .flat_map(|(i, first)| items[i + 1..].iter().map(move |second| (first, second)))
        .filter(|(first, second)| first.price + second.price == amount)
        .map(|(first, second)| (first.title, second.title))
        .collect()
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    const ITEMS: [Item; 4] = [
        Item {
            title: "ラムダの森",
            price: 2800,
        },
        Item {
            title: "再帰の庭",
            price: 2200,
        },
        Item {
            title: "遅延の海",
            price: 1800,
        },
        Item {
            title: "合成の丘",
            price: 3200,
        },
    ];

    #[test]
    fn 予算に収まる週を求める() {
        // #region weeks-use
        assert_eq!(weeks_until(2000, 2800), 4);
        // #endregion
        assert_eq!(weeks_until(2800, 2800), 0);
    }

    #[test]
    fn 店ごとの売上を合計する() {
        // #region totals-use
        let sales = [("駅前店", 2800), ("港町店", 2200), ("港町店", 2800)]
            .map(|(store, amount)| Sale { store, amount });

        let expected = BTreeMap::from([("駅前店", 2800), ("港町店", 5000)]);
        assert_eq!(totals_by_store(&sales), expected);
        // #endregion
    }

    #[test]
    fn ちょうどの金額になる二冊の組を探す() {
        // #region pairs-use
        let expected = [("ラムダの森", "再帰の庭"), ("遅延の海", "合成の丘")];
        assert_eq!(pairs(&ITEMS, 5000), expected);
        // #endregion
        assert!(pairs(&ITEMS, 3600).is_empty());
    }
}
