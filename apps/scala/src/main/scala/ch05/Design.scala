package ch05

// #region item
case class Item(title: String, price: Int)
// #endregion

object Design:
  // #region estimate
  def estimate(title: String, quantity: Int)(findPrice: String => Int): Int =
    findPrice(title) * quantity
  // #endregion

  // #region rules
  def memberDiscount(price: Int): Int = price * 90 / 100

  def coupon(amount: Int)(price: Int): Int = 0 max (price - amount)

  def applyRules(price: Int)(rules: (Int => Int)*): Int =
    Function.chain(rules)(price)
  // #endregion

  // #region search
  def titled(keyword: String)(item: Item): Boolean = item.title.contains(keyword)

  def upTo(price: Int)(item: Item): Boolean = item.price <= price

  def search(items: List[Item])(conditions: (Item => Boolean)*): List[Item] =
    items.filter(item => conditions.forall(_(item)))
  // #endregion
