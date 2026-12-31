package ch04

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class InventoryTest : StringSpec({
    val books = listOf(
        Book("ラムダの森", "青葉書房", 2800, 3, listOf("Java", "入門")),
        Book("再帰の庭", "山吹社", 3600, 0, listOf("理論", "Haskell")),
        Book("関数合成のレシピ", "青葉書房", 3200, 5, listOf("Java", "設計")),
        Book("はじめてのラムダ式", "若草出版", 2200, 8, listOf("Java", "入門")),
        Book("型と証明", "山吹社", 5200, 1, listOf("理論")),
    )

    "タグごとに本の数を数える" {
        countByTag(books) shouldBe mapOf("Haskell" to 1, "Java" to 3, "入門" to 2, "理論" to 2, "設計" to 1)
    }

    "3,000 円以上の書名を出版社ごとに集める。該当がない出版社も残す" {
        expensiveTitlesByPublisher(books) shouldBe mapOf(
            "山吹社" to listOf("再帰の庭", "型と証明"),
            "若草出版" to emptyList(),
            "青葉書房" to listOf("関数合成のレシピ"),
        )
    }

    "最安値と最高値を同時に求める" {
        priceRange(books) shouldBe PriceRange(2200, 5200)
        priceRange(emptyList()) shouldBe null
    }
})
