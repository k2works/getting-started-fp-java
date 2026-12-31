package ch13

// #region parse
data class Sale(val store: String, val amount: Int)

sealed interface Line {
    data class Parsed(val sale: Sale) : Line
    data class Failed(val reason: String) : Line
}

fun parse(line: String): Line {
    val columns = line.split(",")
    if (columns.size != 4) return Line.Failed("列の数が違います: $line")
    val quantity = columns[2].toIntOrNull()
    val price = columns[3].toIntOrNull()
    return if (quantity == null || price == null) {
        Line.Failed("数値ではありません: $line")
    } else {
        Line.Parsed(Sale(columns[0], quantity * price))
    }
}
// #endregion

// #region summarize
data class Report(val totals: List<Pair<String, Int>>, val failures: List<String>)

fun summarize(lines: List<String>): Report {
    val results = lines.map(::parse)
    val totals = results.filterIsInstance<Line.Parsed>()
        .groupingBy { it.sale.store }
        .fold(0) { total, line -> total + line.sale.amount }
    return Report(
        totals = totals.toList().sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first }),
        failures = results.filterIsInstance<Line.Failed>().map { it.reason },
    )
}
// #endregion

// #region render
fun render(report: Report): List<String> = buildList {
    add("売上レポート")
    report.totals.forEach { (store, amount) -> add("$store: $amount 円") }
    add("合計: ${report.totals.sumOf { it.second }} 円")
    add("読めなかった行: ${report.failures.size}")
}
// #endregion
