use std::cell::Cell;
use std::cmp::Reverse;

// #region featured
pub struct Book {
    pub title: &'static str,
    pub price: u32,
    pub rating: f64,
    pub stock: u32,
}

pub fn featured(books: &[Book]) -> Vec<&'static str> {
    let mut selected: Vec<_> = books
        .iter()
        .filter(|book| book.stock > 0)
        .filter(|book| book.rating >= 4.0)
        .collect();
    selected.sort_by_key(|book| Reverse(book.price));
    selected.iter().take(2).map(|book| book.title).collect()
}
// #endregion

// #region capture
pub fn discount_later(price: u32) -> u32 {
    let rate = Cell::new(90);
    let discounted = || price * rate.get() / 100;
    rate.set(50);
    discounted()
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    fn book(title: &'static str, price: u32, rating: f64, stock: u32) -> Book {
        Book {
            title,
            price,
            rating,
            stock,
        }
    }

    #[test]
    fn 在庫のある高評価の本を高い順に二冊まで選ぶ() {
        // #region featured-use
        let books = [
            book("再帰の庭", 2200, 4.1, 3),
            book("ラムダの森", 2800, 4.6, 5),
            book("遅延の海", 3600, 4.5, 0),
            book("合成の丘", 3200, 4.8, 9),
            book("型と証明", 3400, 3.9, 4),
        ];
        assert_eq!(featured(&books), ["合成の丘", "ラムダの森"]);
        // #endregion
    }

    #[test]
    fn セルを捕捉すると後からの変更が見える() {
        // #region capture-use
        assert_eq!(discount_later(1000), 500);
        // #endregion
    }
}
