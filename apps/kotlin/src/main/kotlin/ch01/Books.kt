package ch01

// #region book
data class Book(val title: String, val rating: Double, val reviewCount: Int, val stock: Int)
// #endregion

// #region out-of-stock
fun hasOutOfStock(books: List<Book>): Boolean =
    books.any { it.stock == 0 }
// #endregion

// #region highly-rated
fun totalReviewsOfHighlyRated(books: List<Book>): Int =
    books.filter { it.rating >= 4.0 }.sumOf { it.reviewCount }
// #endregion

// #region total-reviews
fun totalReviews(books: List<Book>, condition: (Book) -> Boolean): Int =
    books.filter(condition).sumOf { it.reviewCount }
// #endregion
