use std::collections::BTreeMap;

// #region book
pub struct Book {
    pub title: String,
    pub author: String,
    pub category: String,
    pub price: u32,
    pub year: u32,
}
// #endregion

// #region valid
pub fn is_valid_isbn(isbn: &str) -> bool {
    let digits: Vec<u32> = isbn.chars().filter_map(|c| c.to_digit(10)).collect();
    let checksum: u32 = digits
        .iter()
        .zip([1, 3].into_iter().cycle())
        .map(|(digit, weight)| digit * weight)
        .sum();
    digits.len() == 13 && checksum.is_multiple_of(10)
}
// #endregion

// #region author-newest
pub fn sort_by_author_then_newest(books: &[Book]) -> Vec<&Book> {
    let mut sorted: Vec<&Book> = books.iter().collect();
    sorted.sort_by(|a, b| a.author.cmp(&b.author).then_with(|| b.year.cmp(&a.year)));
    sorted
}
// #endregion

// #region by-category
pub fn titles_by_category(books: &[Book]) -> BTreeMap<&str, Vec<&str>> {
    books.iter().fold(BTreeMap::new(), |mut titles, book| {
        titles
            .entry(book.category.as_str())
            .or_insert_with(Vec::new)
            .push(book.title.as_str());
        titles
    })
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    fn book(title: &str, author: &str, category: &str, price: u32, year: u32) -> Book {
        Book {
            title: title.to_string(),
            author: author.to_string(),
            category: category.to_string(),
            price,
            year,
        }
    }

    fn books() -> Vec<Book> {
        vec![
            book("ラムダの森", "Aoki", "入門", 2800, 2024),
            book("再帰の庭", "Chiba", "理論", 3600, 2021),
            book("関数合成のレシピ", "Baba", "実践", 3200, 2025),
            book("はじめてのラムダ式", "Aoki", "入門", 2200, 2026),
            book("型と証明", "Chiba", "理論", 5200, 2023),
        ]
    }

    #[test]
    fn 検査数字が合う13桁の番号を正しいと判定する() {
        assert!(is_valid_isbn("978-4-9999-9999-6"));
    }

    #[test]
    fn 誤りと桁数の不足と空文字列を誤りと判定する() {
        assert!(!is_valid_isbn("978-4-9999-9998-6"));
        assert!(!is_valid_isbn("978-4-9999-9999"));
        assert!(!is_valid_isbn(""));
    }

    #[test]
    fn 著者の順に並べ同じ著者の本は新しい順に並べる() {
        let books = books();
        let titles: Vec<&str> = sort_by_author_then_newest(&books)
            .iter()
            .map(|book| book.title.as_str())
            .collect();

        assert_eq!(
            titles,
            [
                "はじめてのラムダ式",
                "ラムダの森",
                "関数合成のレシピ",
                "型と証明",
                "再帰の庭"
            ]
        );
    }

    #[test]
    fn 分類ごとに書名をまとめる() {
        assert_eq!(
            titles_by_category(&books()),
            BTreeMap::from([
                ("入門", vec!["ラムダの森", "はじめてのラムダ式"]),
                ("実践", vec!["関数合成のレシピ"]),
                ("理論", vec!["再帰の庭", "型と証明"]),
            ])
        );
    }
}
