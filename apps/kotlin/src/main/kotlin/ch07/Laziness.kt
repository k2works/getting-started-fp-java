package ch07

// #region page
class BookPage(val title: String, load: () -> List<String>) {
    val recommendations: List<String> by lazy(load)
}
// #endregion

// #region ship
fun canShip(inStock: () -> Boolean, deliverable: () -> Boolean): Boolean =
    inStock() && deliverable()
// #endregion

// #region deliveries
fun deliveries(first: Int, interval: Int): Sequence<Int> =
    generateSequence(first) { it + interval }
// #endregion
