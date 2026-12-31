package ch07

// #region page
class BookPage(val title: String, load: => List[String]):
  lazy val recommendations: List[String] = load
// #endregion

object Laziness:
  // #region ship
  def canShip(inStock: => Boolean, deliverable: => Boolean): Boolean =
    inStock && deliverable
  // #endregion

  // #region deliveries
  def deliveries(first: Int, interval: Int): LazyList[Int] =
    LazyList.iterate(first)(_ + interval)
  // #endregion
