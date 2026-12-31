package ch02

object Catalog:
  // #region containing
  def containing(keyword: String)(title: String): Boolean =
    title.contains(keyword)
  // #endregion

  // #region describe-first
  def describeFirst(titles: List[String], prefix: String): String =
    titles
      .find(_.startsWith(prefix))
      .map(title => s"見つかりました: $title")
      .getOrElse("該当なし")
  // #endregion

  // #region join-labels
  def joinLabels(titles: List[String]): String =
    titles.map(title => s"『$title』").mkString("、")
  // #endregion
