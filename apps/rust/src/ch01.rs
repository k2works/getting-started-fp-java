// #region book
pub struct Book {
    pub title: String,
    pub rating: f64,
    pub review_count: u32,
    pub stock: u32,
}
// #endregion

// #region out-of-stock
pub fn has_out_of_stock(books: &[Book]) -> bool {
    books.iter().any(|book| book.stock == 0)
}
// #endregion

// #region highly-rated
pub fn total_reviews_of_highly_rated(books: &[Book]) -> u32 {
    books
        .iter()
        .filter(|book| book.rating >= 4.0)
        .map(|book| book.review_count)
        .sum()
}
// #endregion

// #region total-reviews
pub fn total_reviews(books: &[Book], condition: impl Fn(&Book) -> bool) -> u32 {
    books
        .iter()
        .filter(|book| condition(book))
        .map(|book| book.review_count)
        .sum()
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    fn book(title: &str, rating: f64, review_count: u32, stock: u32) -> Book {
        Book {
            title: title.to_string(),
            rating,
            review_count,
            stock,
        }
    }

    fn books() -> Vec<Book> {
        vec![
            book("はじめてのラムダ式", 4.5, 120, 3),
            book("ストリームの歩き方", 3.8, 45, 0),
            book("関数合成のレシピ", 4.0, 80, 5),
            book("再帰の庭", 3.2, 10, 2),
            book("遅延評価の夜明け", 4.7, 200, 1),
        ]
    }

    #[test]
    fn 在庫が_0_の本が_1_冊でもあれば_true_を返す() {
        assert!(has_out_of_stock(&books()));
    }

    #[test]
    fn すべての本に在庫があれば_false_を返す() {
        assert!(!has_out_of_stock(&[book("再帰の庭", 3.2, 10, 2)]));
    }

    #[test]
    fn 評価が_4_0_以上の本のレビュー件数を合計する() {
        assert_eq!(total_reviews_of_highly_rated(&books()), 400);
    }

    #[test]
    fn 本が_1_冊もなければ_合計は_0_で在庫切れもない() {
        assert_eq!(total_reviews_of_highly_rated(&[]), 0);
        assert!(!has_out_of_stock(&[]));
    }

    #[test]
    fn 渡した条件に合う本のレビュー件数だけを合計する() {
        let books = books();
        // #region total-reviews-use
        assert_eq!(total_reviews(&books, |book| book.rating >= 4.0), 400);
        assert_eq!(total_reviews(&books, |book| book.stock == 0), 45);
        assert_eq!(total_reviews(&books, |_| true), 455);
        // #endregion
    }
}
