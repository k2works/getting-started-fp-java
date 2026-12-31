package ch10

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class LookupTest : StringSpec({
    // #region source
    val titles = mapOf("9780000000002" to "ラムダの森", "9780000000019" to "再帰の庭")

    fun find(isbn: String): String =
        titles[isbn] ?: throw LookupException("見つかりません: $isbn")
    // #endregion

    "失敗したら、その先の処理を飛ばす" {
        // #region title-of-use
        titleOf("978-0-00-000000-2", ::find).getOrNull() shouldBe "ラムダの森"
        titleOf("9780000000026", ::find).exceptionOrNull()?.message shouldBe "見つかりません: 9780000000026"
        titleOf("978", ::find).exceptionOrNull()?.message shouldBe "ISBN が正しくありません: 978"
        // #endregion
        validate("9780000000001").isFailure shouldBe true
    }

    "すべて成功したときだけ、リストを返す" {
        // #region all-titles-use
        allTitles(listOf("9780000000002", "9780000000019"), ::find) shouldBe
            Result.success(listOf("ラムダの森", "再帰の庭"))
        allTitles(listOf("9780000000002", "9780000000026", "978"), ::find)
            .exceptionOrNull()?.message shouldBe "見つかりません: 9780000000026"
        // #endregion
    }
})
