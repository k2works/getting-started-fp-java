package ch02

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class CatalogTest : StringSpec({
    val titles = listOf("ラムダの森", "再帰の庭", "関数合成のレシピ", "はじめてのラムダ式", "型と証明")

    "キーワードから条件を作る" {
        // #region containing-use
        titles.filter(containing("ラムダ")) shouldBe listOf("ラムダの森", "はじめてのラムダ式")
        titles.filter(containing("再帰")) shouldBe listOf("再帰の庭")
        // #endregion
    }

    "最初に見つかった書名を知らせる" {
        describeFirst(titles, "再帰") shouldBe "見つかりました: 再帰の庭"
    }

    "見つからなければ、その旨を知らせる" {
        describeFirst(titles, "圏論") shouldBe "該当なし"
    }

    "囲んだ書名を読点でつなぐ" {
        joinLabels(listOf("ラムダの森", "再帰の庭", "型と証明")) shouldBe "『ラムダの森』、『再帰の庭』、『型と証明』"
        joinLabels(emptyList()) shouldBe ""
    }
})
