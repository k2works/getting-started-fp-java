package ch09

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

// #region quote
data class Quote(val store: String, val total: Int, val inStock: Boolean = true)
// #endregion

// #region cheapest
fun pick(quotes: List<Quote>): Quote? =
    quotes.filter { it.inStock }.minByOrNull { it.total }

fun cheapest(stores: List<String>, inquire: (String) -> Quote): Quote? =
    pick(stores.map(inquire))
// #endregion

// #region concurrent
suspend fun cheapestConcurrently(stores: List<String>, inquire: suspend (String) -> Quote): Quote? =
    coroutineScope {
        pick(stores.map { async { inquire(it) } }.awaitAll())
    }
// #endregion
