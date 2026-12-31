package ch06

import java.nio.file.Path
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock
import kotlin.io.path.bufferedWriter

data class Sale(val title: String, val amount: Int)

// #region write-sales
fun writeSales(file: Path, sales: List<Sale>) =
    file.bufferedWriter().use { writer ->
        sales.forEach { writer.write("${it.title},${it.amount}\n") }
    }
// #endregion

// #region around
fun <T> opened(log: MutableList<String>, action: () -> T): T {
    log += "開店"
    try {
        return action()
    } finally {
        log += "閉店"
    }
}
// #endregion

// #region reserve
class Stock(private var remaining: Int) {
    private val lock = ReentrantLock()

    fun reserve(quantity: Int): Boolean = lock.withLock {
        if (remaining < quantity) return false
        remaining -= quantity
        true
    }

    fun remaining(): Int = lock.withLock { remaining }
}
// #endregion
