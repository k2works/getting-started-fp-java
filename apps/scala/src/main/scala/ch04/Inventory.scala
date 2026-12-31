package ch04

// #region book
case class Book(title: String, publisher: String, price: Int, stock: Int, tags: List[String])
// #endregion

case class PriceRange(lowest: Int, highest: Int)

object Inventory:
  // #region count
  def countByTag(books: List[Book]): Map[String, Int] =
    books.flatMap(_.tags).groupMapReduce(identity)(_ => 1)(_ + _)
  // #endregion

  // #region expensive
  def expensiveTitlesByPublisher(books: List[Book]): Map[String, List[String]] =
    books
      .groupBy(_.publisher)
      .map((publisher, group) => publisher -> group.filter(_.price >= 3000).map(_.title))
  // #endregion

  // #region price-range
  def priceRange(books: List[Book]): Option[PriceRange] =
    books
      .map(book => PriceRange(book.price, book.price))
      .reduceOption((a, b) => PriceRange(a.lowest min b.lowest, a.highest max b.highest))
  // #endregion
