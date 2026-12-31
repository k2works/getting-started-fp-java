package ch12

// #region featured
data class Book(val title: String, val price: Int, val rating: Double, val stock: Int)

fun featured(books: List<Book>): List<String> =
    books
        .filter { it.stock > 0 }
        .filter { it.rating >= 4.0 }
        .sortedByDescending { it.price }
        .take(2)
        .map { it.title }
// #endregion

// #region capture
fun discountLater(price: Int): Int {
    var rate = 90
    val discounted = { price * rate / 100 }
    rate = 50
    return discounted()
}
// #endregion
