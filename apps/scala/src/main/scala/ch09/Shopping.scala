package ch09

import scala.concurrent.{ExecutionContext, Future}

// #region quote
case class Quote(store: String, total: Int, inStock: Boolean = true)
// #endregion

object Shopping:
  // #region cheapest
  def pick(quotes: List[Quote]): Option[Quote] =
    quotes.filter(_.inStock).minByOption(_.total)

  def cheapest(stores: List[String])(inquire: String => Quote): Option[Quote] =
    pick(stores.map(inquire))
  // #endregion

  // #region concurrent
  def cheapestConcurrently(stores: List[String])(inquire: String => Quote)(using
      ExecutionContext
  ): Future[Option[Quote]] =
    Future.traverse(stores)(store => Future(inquire(store))).map(pick)
  // #endregion
