package ch05

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class DesignTest : StringSpec({
    val items = listOf(
        Item("ラムダの森", 2800),
        Item("はじめてのラムダ式", 2200),
        Item("型と証明", 5200),
    )

    "価格の取得方法を渡して見積もる" {
        // #region estimate-use
        estimate("ラムダの森", 3) { 1_000 } shouldBe 3_000

        val prices = mapOf("ラムダの森" to 2_800, "型と証明" to 5_200)
        estimate("型と証明", 2, prices::getValue) shouldBe 10_400
        // #endregion
    }

    "規則は渡した順に重なる" {
        // #region rules-use
        applyRules(2_800, ::memberDiscount, coupon(500)) shouldBe 2_020
        applyRules(2_800, coupon(500), ::memberDiscount) shouldBe 2_070
        // #endregion
        applyRules(2_800) shouldBe 2_800
        applyRules(300, coupon(500)) shouldBe 0
    }

    "条件を並べて商品を探す" {
        // #region search-use
        val found = search(items) {
            titled("ラムダ")
            upTo(2_500)
        }

        found.map { it.title } shouldBe listOf("はじめてのラムダ式")
        // #endregion
        search(items) {} shouldBe items
    }
})
