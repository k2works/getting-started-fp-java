package ch01

// #region book
case class Book(title: String, rating: Double, reviewCount: Int, stock: Int)
// #endregion

object Books:
  // #region out-of-stock
  def hasOutOfStock(books: List[Book]): Boolean =
    books.exists(_.stock == 0)
  // #endregion

  // #region highly-rated
  def totalReviewsOfHighlyRated(books: List[Book]): Int =
    books.filter(_.rating >= 4.0).map(_.reviewCount).sum
  // #endregion

  // #region total-reviews
  def totalReviews(books: List[Book])(condition: Book => Boolean): Int =
    books.filter(condition).map(_.reviewCount).sum
  // #endregion
