package ch11

// #region data
case class Item(title: String, price: Int)

case class Sale(store: String, amount: Int)
// #endregion

object Refactoring:
  // #region weeks
  def weeksUntil(budget: Int, price: Int): Int =
    Iterator.iterate(price)(_ * 90 / 100).takeWhile(_ > budget).size
  // #endregion

  // #region totals
  def totalsByStore(sales: List[Sale]): Map[String, Int] =
    sales.groupMapReduce(_.store)(_.amount)(_ + _)
  // #endregion

  // #region pairs
  def pairs(items: List[Item], amount: Int): List[(String, String)] =
    for
      case first :: rest <- items.tails.toList
      second <- rest
      if first.price + second.price == amount
    yield (first.title, second.title)
  // #endregion
