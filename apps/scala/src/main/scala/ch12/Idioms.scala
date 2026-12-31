package ch12

object Idioms:
  // #region featured
  case class Book(title: String, price: Int, rating: Double, stock: Int)

  def featured(books: List[Book]): List[String] =
    books
      .filter(_.stock > 0)
      .filter(_.rating >= 4.0)
      .sortBy(-_.price)
      .take(2)
      .map(_.title)
  // #endregion

  // #region capture
  def discountLater(price: Int): Int =
    var rate = 90
    val discounted = () => price * rate / 100
    rate = 50
    discounted()
  // #endregion
