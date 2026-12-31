package ch03

// #region book
data class Book(val title: String, val author: String, val category: String, val price: Int, val year: Int)
// #endregion

// #region valid
fun isValidIsbn(isbn: String): Boolean {
    val digits = isbn.filter(Char::isDigit).map(Char::digitToInt)
    return digits.size == 13 &&
        digits.mapIndexed { i, digit -> if (i % 2 == 0) digit else digit * 3 }.sum() % 10 == 0
}
// #endregion

// #region author-newest
fun sortByAuthorThenNewest(books: List<Book>): List<Book> =
    books.sortedWith(compareBy<Book> { it.author }.thenByDescending { it.year })
// #endregion

// #region by-category
fun titlesByCategory(books: List<Book>): Map<String, List<String>> =
    books.groupBy({ it.category }, { it.title })
// #endregion
