package ch03

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class BookshelfTest : StringSpec({
    val books = listOf(
        Book("ラムダの森", "Aoki", "入門", 2800, 2024),
        Book("再帰の庭", "Chiba", "理論", 3600, 2021),
        Book("関数合成のレシピ", "Baba", "実践", 3200, 2025),
        Book("はじめてのラムダ式", "Aoki", "入門", 2200, 2026),
        Book("型と証明", "Chiba", "理論", 5200, 2023),
    )

    "検査数字が合う 13 桁の番号を正しいと判定する" {
        isValidIsbn("978-4-9999-9999-6") shouldBe true
    }

    "1 桁の誤り、桁数の不足、空文字列を誤りと判定する" {
        isValidIsbn("978-4-9999-9998-6") shouldBe false
        isValidIsbn("978-4-9999-9999") shouldBe false
        isValidIsbn("") shouldBe false
    }

    "著者の順に並べ、同じ著者の本は新しい順に並べる" {
        sortByAuthorThenNewest(books).map { it.title } shouldBe
            listOf("はじめてのラムダ式", "ラムダの森", "関数合成のレシピ", "型と証明", "再帰の庭")
    }

    "分類ごとに書名をまとめる" {
        titlesByCategory(books) shouldBe mapOf(
            "入門" to listOf("ラムダの森", "はじめてのラムダ式"),
            "実践" to listOf("関数合成のレシピ"),
            "理論" to listOf("再帰の庭", "型と証明"),
        )
    }
})
