package ch03

// #region book
case class Book(title: String, author: String, category: String, price: Int, year: Int)
// #endregion

object Bookshelf:
  // #region valid
  def isValidIsbn(isbn: String): Boolean =
    val digits = isbn.filter(_.isDigit).map(_.asDigit)
    val weighted = digits.zipWithIndex.map((digit, i) => if i % 2 == 0 then digit else digit * 3)
    digits.size == 13 && weighted.sum % 10 == 0
  // #endregion

  // #region author-newest
  def sortByAuthorThenNewest(books: List[Book]): List[Book] =
    books.sortBy(book => (book.author, -book.year))
  // #endregion

  // #region by-category
  def titlesByCategory(books: List[Book]): Map[String, List[String]] =
    books.groupMap(_.category)(_.title)
  // #endregion
