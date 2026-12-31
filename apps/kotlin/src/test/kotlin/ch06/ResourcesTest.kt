package ch06

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import java.util.concurrent.Callable
import java.util.concurrent.Executors
import kotlin.io.path.createTempFile
import kotlin.io.path.deleteExisting
import kotlin.io.path.readLines

class ResourcesTest : StringSpec({
    "売上を 1 行ずつ書き出す" {
        val file = createTempFile("sales", ".csv")

        writeSales(file, listOf(Sale("ラムダの森", 2800), Sale("型と証明", 5200)))

        file.readLines() shouldBe listOf("ラムダの森,2800", "型と証明,5200")
        file.deleteExisting()
    }

    "例外が起きても、閉店を記録する" {
        // #region around-use
        val log = mutableListOf<String>()

        opened(log) { log += "販売" }
        shouldThrow<IllegalStateException> { opened(log) { error("停電") } }

        log shouldBe listOf("開店", "販売", "閉店", "開店", "閉店")
        // #endregion
    }

    "100 人が同時に注文しても、在庫の 10 冊より多くは引き当てない" {
        val stock = Stock(10)

        val accepted = Executors.newVirtualThreadPerTaskExecutor().use { executor ->
            List(100) { executor.submit(Callable { stock.reserve(1) }) }.count { it.get() }
        }

        accepted shouldBe 10
        stock.remaining() shouldBe 0
        stock.reserve(1) shouldBe false
    }
})
