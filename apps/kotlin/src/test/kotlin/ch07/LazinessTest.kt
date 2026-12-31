package ch07

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class LazinessTest : StringSpec({
    "おすすめは、見るまで準備しない。準備は 1 回だけ" {
        // #region page-use
        var loaded = 0
        val page = BookPage("ラムダの森") {
            loaded++
            listOf("再帰の庭")
        }

        page.title shouldBe "ラムダの森"
        loaded shouldBe 0

        page.recommendations shouldBe listOf("再帰の庭")
        page.recommendations shouldBe listOf("再帰の庭")
        loaded shouldBe 1
        // #endregion
    }

    "在庫がなければ、配送先を照会しない" {
        // #region ship-use
        canShip({ false }, { error("配送先を照会した") }) shouldBe false
        // #endregion
        canShip({ true }, { true }) shouldBe true
    }

    "無限に続く配本日から、必要な分だけ取り出す" {
        // #region deliveries-use
        val days = deliveries(1, 14)

        days.take(3).toList() shouldBe listOf(1, 15, 29)
        days.takeWhile { it <= 60 }.count() shouldBe 5
        // #endregion
    }
})
