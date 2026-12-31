package ch11

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class RefactoringTest : StringSpec({
    val items = listOf(Item("ラムダの森", 2800), Item("再帰の庭", 2200), Item("遅延の海", 1800), Item("合成の丘", 3200))

    "予算に収まる週を求める" {
        // #region weeks-use
        weeksUntil(budget = 2_000, price = 2_800) shouldBe 4
        // #endregion
        weeksUntil(2_800, 2_800) shouldBe 0
    }

    "店ごとの売上を合計する" {
        // #region totals-use
        val sales = listOf(Sale("駅前店", 2_800), Sale("港町店", 2_200), Sale("港町店", 2_800))
        totalsByStore(sales) shouldBe mapOf("駅前店" to 2_800, "港町店" to 5_000)
        // #endregion
    }

    "ちょうどの金額になる 2 冊の組を探す" {
        // #region pairs-use
        pairs(items, 5_000).toList() shouldBe listOf("ラムダの森" to "再帰の庭", "遅延の海" to "合成の丘")
        // #endregion
        pairs(items, 3_600).toList() shouldBe emptyList()
    }
})
