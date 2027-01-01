package ch12

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class IdiomsTest : StringSpec({
    "在庫のある高評価の本を、高い順に 2 冊まで選ぶ" {
        // #region featured-use
        val books = listOf(
            Book("再帰の庭", 2_200, 4.1, 3),
            Book("ラムダの森", 2_800, 4.6, 5),
            Book("遅延の海", 3_600, 4.5, 0),
            Book("合成の丘", 3_200, 4.8, 9),
            Book("型と証明", 3_400, 3.9, 4),
        )
        featured(books) shouldBe listOf("合成の丘", "ラムダの森")
        // #endregion
    }

    "捕捉した変数を後から変えると、結果が変わる" {
        // #region capture-use
        discountLater(1_000) shouldBe 500
        // #endregion
    }
})
