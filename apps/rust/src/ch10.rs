// #region validate
#[derive(Debug, PartialEq)]
pub enum LookupError {
    InvalidIsbn(String),
    NotFound(String),
}

pub fn validate(input: &str) -> Result<String, LookupError> {
    let isbn = input.replace('-', "");
    let digits: Option<Vec<u32>> = isbn.chars().map(|c| c.to_digit(10)).collect();
    match digits {
        Some(digits) if digits.len() == 13 && checksum(&digits).is_multiple_of(10) => Ok(isbn),
        _ => Err(LookupError::InvalidIsbn(input.to_string())),
    }
}

fn checksum(digits: &[u32]) -> u32 {
    digits
        .iter()
        .zip([1, 3].iter().cycle())
        .map(|(digit, weight)| digit * weight)
        .sum()
}
// #endregion

// #region title-of
pub fn title_of(
    input: &str,
    find: impl Fn(&str) -> Result<String, LookupError>,
) -> Result<String, LookupError> {
    let isbn = validate(input)?;
    let title = find(&isbn)?;
    Ok(title)
}
// #endregion

// #region all-titles
pub fn all_titles(
    inputs: &[&str],
    find: impl Fn(&str) -> Result<String, LookupError>,
) -> Result<Vec<String>, LookupError> {
    inputs.iter().map(|input| title_of(input, &find)).collect()
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    // #region source
    fn find(isbn: &str) -> Result<String, LookupError> {
        match isbn {
            "9780000000002" => Ok("ラムダの森".to_string()),
            "9780000000019" => Ok("再帰の庭".to_string()),
            _ => Err(LookupError::NotFound(isbn.to_string())),
        }
    }
    // #endregion

    #[test]
    fn 失敗したらその先の処理を飛ばす() {
        // #region title-of-use
        assert_eq!(
            title_of("978-0-00-000000-2", find),
            Ok("ラムダの森".to_string())
        );
        assert_eq!(
            title_of("9780000000026", find),
            Err(LookupError::NotFound("9780000000026".to_string()))
        );
        assert_eq!(
            title_of("978", find),
            Err(LookupError::InvalidIsbn("978".to_string()))
        );
        // #endregion
        assert!(validate("9780000000001").is_err());
    }

    #[test]
    fn すべて成功したときだけリストを返す() {
        // #region all-titles-use
        assert_eq!(
            all_titles(&["9780000000002", "9780000000019"], find),
            Ok(vec!["ラムダの森".to_string(), "再帰の庭".to_string()])
        );
        assert_eq!(
            all_titles(&["9780000000002", "9780000000026", "978"], find),
            Err(LookupError::NotFound("9780000000026".to_string()))
        );
        // #endregion
    }
}
