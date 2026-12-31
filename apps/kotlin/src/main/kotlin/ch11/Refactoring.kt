package ch11

// #region data
data class Item(val title: String, val price: Int)

data class Sale(val store: String, val amount: Int)
// #endregion

// #region weeks
fun weeksUntil(budget: Int, price: Int): Int =
    generateSequence(price) { it * 90 / 100 }
        .takeWhile { it > budget }
        .count()
// #endregion

// #region totals
fun totalsByStore(sales: List<Sale>): Map<String, Int> =
    sales.groupingBy { it.store }.fold(0) { total, sale -> total + sale.amount }
// #endregion

// #region pairs
fun pairs(items: List<Item>, amount: Int): Sequence<Pair<String, String>> = sequence {
    for ((i, first) in items.withIndex()) {
        for (second in items.drop(i + 1)) {
            if (first.price + second.price == amount) yield(first.title to second.title)
        }
    }
}
// #endregion
