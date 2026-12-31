package ch05

// #region item
data class Item(val title: String, val price: Int)
// #endregion

// #region estimate
fun estimate(title: String, quantity: Int, findPrice: (String) -> Int): Int =
    findPrice(title) * quantity
// #endregion

// #region rules
fun memberDiscount(price: Int): Int = price * 90 / 100

fun coupon(amount: Int): (Int) -> Int = { price -> maxOf(0, price - amount) }

fun applyRules(price: Int, vararg rules: (Int) -> Int): Int =
    rules.fold(price) { current, rule -> rule(current) }
// #endregion

// #region search
class Query {
    private val conditions = mutableListOf<(Item) -> Boolean>()

    fun titled(keyword: String) {
        conditions += { keyword in it.title }
    }

    fun upTo(price: Int) {
        conditions += { it.price <= price }
    }

    fun matches(item: Item): Boolean = conditions.all { it(item) }
}

fun search(items: List<Item>, build: Query.() -> Unit): List<Item> =
    items.filter(Query().apply(build)::matches)
// #endregion
