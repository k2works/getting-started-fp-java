use std::collections::BTreeMap;

// #region book
pub struct Book {
    pub title: String,
    pub publisher: String,
    pub price: u32,
    pub stock: u32,
    pub tags: Vec<String>,
}
// #endregion

#[derive(Debug, PartialEq)]
pub struct PriceRange {
    pub lowest: u32,
    pub highest: u32,
}

// #region count
pub fn count_by_tag(books: &[Book]) -> BTreeMap<&str, u32> {
    books
        .iter()
        .flat_map(|book| &book.tags)
        .fold(BTreeMap::new(), |mut counts, tag| {
            *counts.entry(tag.as_str()).or_default() += 1;
            counts
        })
}
// #endregion

// #region expensive
pub fn expensive_titles_by_publisher(books: &[Book]) -> BTreeMap<&str, Vec<&str>> {
    books.iter().fold(BTreeMap::new(), |mut titles, book| {
        let group: &mut Vec<&str> = titles.entry(book.publisher.as_str()).or_default();
        if book.price >= 3000 {
            group.push(book.title.as_str());
        }
        titles
    })
}
// #endregion

// #region price-range
pub fn price_range(books: &[Book]) -> Option<PriceRange> {
    books
        .iter()
        .map(|book| PriceRange {
            lowest: book.price,
            highest: book.price,
        })
        .reduce(|a, b| PriceRange {
            lowest: a.lowest.min(b.lowest),
            highest: a.highest.max(b.highest),
        })
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    fn book(title: &str, publisher: &str, price: u32, stock: u32, tags: &[&str]) -> Book {
        Book {
            title: title.to_string(),
            publisher: publisher.to_string(),
            price,
            stock,
            tags: tags.iter().map(|tag| tag.to_string()).collect(),
        }
    }

    fn books() -> Vec<Book> {
        vec![
            book("ラムダの森", "青葉書房", 2800, 3, &["Java", "入門"]),
            book("再帰の庭", "山吹社", 3600, 0, &["理論", "Haskell"]),
            book("関数合成のレシピ", "青葉書房", 3200, 5, &["Java", "設計"]),
            book("はじめてのラムダ式", "若草出版", 2200, 8, &["Java", "入門"]),
            book("型と証明", "山吹社", 5200, 1, &["理論"]),
        ]
    }

    #[test]
    fn タグごとに本の数を数える() {
        assert_eq!(
            count_by_tag(&books()),
            BTreeMap::from([
                ("Haskell", 1),
                ("Java", 3),
                ("入門", 2),
                ("理論", 2),
                ("設計", 1)
            ])
        );
    }

    #[test]
    fn 高い本の書名を出版社ごとに集め該当がない出版社も残す() {
        assert_eq!(
            expensive_titles_by_publisher(&books()),
            BTreeMap::from([
                ("山吹社", vec!["再帰の庭", "型と証明"]),
                ("若草出版", vec![]),
                ("青葉書房", vec!["関数合成のレシピ"]),
            ])
        );
    }

    #[test]
    fn 最安値と最高値を同時に求める() {
        assert_eq!(
            price_range(&books()),
            Some(PriceRange {
                lowest: 2200,
                highest: 5200
            })
        );
        assert_eq!(price_range(&[]), None);
    }
}
