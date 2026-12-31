// #region containing
pub fn containing(keyword: &str) -> impl Fn(&str) -> bool {
    move |title| title.contains(keyword)
}
// #endregion

// #region describe-first
pub fn describe_first(titles: &[&str], prefix: &str) -> String {
    titles
        .iter()
        .find(|title| title.starts_with(prefix))
        .map(|title| format!("見つかりました: {title}"))
        .unwrap_or_else(|| "該当なし".to_string())
}
// #endregion

// #region join-labels
pub fn join_labels(titles: &[&str]) -> String {
    titles
        .iter()
        .map(|title| format!("『{title}』"))
        .collect::<Vec<_>>()
        .join("、")
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    const TITLES: [&str; 5] = [
        "ラムダの森",
        "再帰の庭",
        "関数合成のレシピ",
        "はじめてのラムダ式",
        "型と証明",
    ];

    #[test]
    fn キーワードから条件を作る() {
        // #region containing-use
        let is_lambda_book = containing("ラムダ");
        let found: Vec<&str> = TITLES
            .into_iter()
            .filter(|title| is_lambda_book(title))
            .collect();

        assert_eq!(found, ["ラムダの森", "はじめてのラムダ式"]);
        // #endregion
        assert!(containing("再帰")("再帰の庭"));
    }

    #[test]
    fn 最初に見つかった書名を知らせる() {
        assert_eq!(describe_first(&TITLES, "再帰"), "見つかりました: 再帰の庭");
    }

    #[test]
    fn 見つからなければその旨を知らせる() {
        assert_eq!(describe_first(&TITLES, "圏論"), "該当なし");
    }

    #[test]
    fn 囲んだ書名を読点でつなぐ() {
        assert_eq!(
            join_labels(&["ラムダの森", "再帰の庭", "型と証明"]),
            "『ラムダの森』、『再帰の庭』、『型と証明』"
        );
        assert_eq!(join_labels(&[]), "");
    }
}
