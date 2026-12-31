package ch08

// #region balance
tailrec fun balance(amounts: List<Int>, index: Int = 0, total: Long = 0): Long =
    if (index == amounts.size) total
    else balance(amounts, index + 1, total + amounts[index])
// #endregion

// #region fewest
val cards = listOf(400, 300, 100)

fun fewest(amount: Int): Int {
    val known = mutableMapOf(0 to 0)
    fun solve(rest: Int): Int = known.getOrPut(rest) {
        1 + cards.filter { it <= rest }.minOf { solve(rest - it) }
    }
    return solve(amount)
}
// #endregion
