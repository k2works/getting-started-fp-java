package ch04

// #region book
data class Book(val title: String, val publisher: String, val price: Int, val stock: Int, val tags: List<String>)
// #endregion

data class PriceRange(val lowest: Int, val highest: Int)

// #region count
fun countByTag(books: List<Book>): Map<String, Int> =
    books.flatMap { it.tags }.groupingBy { it }.eachCount()
// #endregion

// #region expensive
fun expensiveTitlesByPublisher(books: List<Book>): Map<String, List<String>> =
    books.groupBy { it.publisher }
        .mapValues { (_, group) -> group.filter { it.price >= 3_000 }.map { it.title } }
// #endregion

// #region price-range
fun priceRange(books: List<Book>): PriceRange? =
    books.map { PriceRange(it.price, it.price) }
        .reduceOrNull { a, b -> PriceRange(minOf(a.lowest, b.lowest), maxOf(a.highest, b.highest)) }
// #endregion
