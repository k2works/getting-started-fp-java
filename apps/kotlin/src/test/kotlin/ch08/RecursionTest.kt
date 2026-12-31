package ch08

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class RecursionTest : StringSpec({
    "100 万件の履歴でも、残高を求められる" {
        // #region balance-use
        balance(listOf(5_000, -2_800, 1_000)) shouldBe 3_200
        balance(List(1_000_000) { 3 }) shouldBe 3_000_000
        // #endregion
        balance(emptyList()) shouldBe 0
    }

    "図書カードの最少の枚数を求める" {
        // #region fewest-use
        fewest(600) shouldBe 2
        fewest(50_000) shouldBe 125
        // #endregion
        fewest(0) shouldBe 0
    }
})
