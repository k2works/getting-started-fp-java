package ch02

// #region containing
fun containing(keyword: String): (String) -> Boolean =
    { title -> keyword in title }
// #endregion

// #region describe-first
fun describeFirst(titles: List<String>, prefix: String): String =
    titles.firstOrNull { it.startsWith(prefix) }
        ?.let { "見つかりました: $it" }
        ?: "該当なし"
// #endregion

// #region join-labels
fun joinLabels(titles: List<String>): String =
    titles.joinToString("、") { "『$it』" }
// #endregion
