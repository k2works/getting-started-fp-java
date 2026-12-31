// #region item
pub struct Item {
    pub title: String,
    pub price: u32,
}
// #endregion

// #region estimate
pub fn estimate(find_price: impl Fn(&str) -> u32, title: &str, quantity: u32) -> u32 {
    find_price(title) * quantity
}
// #endregion

// #region rules
pub fn member_discount(price: u32) -> u32 {
    price * 90 / 100
}

pub fn coupon(amount: u32) -> impl Fn(u32) -> u32 {
    move |price| price.saturating_sub(amount)
}

pub fn apply_rules(price: u32, rules: &[&dyn Fn(u32) -> u32]) -> u32 {
    rules.iter().fold(price, |current, rule| rule(current))
}
// #endregion

// #region search
pub fn titled(keyword: &str) -> impl Fn(&Item) -> bool {
    move |item| item.title.contains(keyword)
}

pub fn up_to(price: u32) -> impl Fn(&Item) -> bool {
    move |item| item.price <= price
}

pub fn search<'a>(items: &'a [Item], conditions: &[&dyn Fn(&Item) -> bool]) -> Vec<&'a Item> {
    items
        .iter()
        .filter(|item| conditions.iter().all(|matches| matches(item)))
        .collect()
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;
    use std::collections::HashMap;

    fn items() -> Vec<Item> {
        [
            ("ラムダの森", 2800),
            ("はじめてのラムダ式", 2200),
            ("型と証明", 5200),
        ]
        .map(|(title, price)| Item {
            title: title.to_string(),
            price,
        })
        .into()
    }

    #[test]
    fn 価格の取得方法を渡して見積もる() {
        // #region estimate-use
        assert_eq!(estimate(|_| 1000, "ラムダの森", 3), 3000);

        let prices = HashMap::from([("ラムダの森", 2800), ("型と証明", 5200)]);
        assert_eq!(estimate(|title| prices[title], "型と証明", 2), 10400);
        // #endregion
    }

    #[test]
    fn 規則は渡した順に重なる() {
        // #region rules-use
        assert_eq!(apply_rules(2800, &[&member_discount, &coupon(500)]), 2020);
        assert_eq!(apply_rules(2800, &[&coupon(500), &member_discount]), 2070);
        // #endregion
        assert_eq!(apply_rules(2800, &[]), 2800);
        assert_eq!(apply_rules(300, &[&coupon(500)]), 0);
    }

    #[test]
    fn 条件を並べて商品を探す() {
        let items = items();
        // #region search-use
        let found = search(&items, &[&titled("ラムダ"), &up_to(2500)]);
        let titles: Vec<&str> = found.iter().map(|item| item.title.as_str()).collect();

        assert_eq!(titles, ["はじめてのラムダ式"]);
        // #endregion
        assert_eq!(search(&items, &[]).len(), 3);
    }
}
