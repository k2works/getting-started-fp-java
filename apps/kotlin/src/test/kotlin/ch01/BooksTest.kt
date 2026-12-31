package ch01

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class BooksTest : StringSpec({
    val books = listOf(
        Book("はじめてのラムダ式", 4.5, 120, 3),
        Book("ストリームの歩き方", 3.8, 45, 0),
        Book("関数合成のレシピ", 4.0, 80, 5),
        Book("再帰の庭", 3.2, 10, 2),
        Book("遅延評価の夜明け", 4.7, 200, 1),
    )

    "在庫が 0 の本が 1 冊でもあれば true を返す" {
        hasOutOfStock(books) shouldBe true
    }

    "すべての本に在庫があれば false を返す" {
        hasOutOfStock(listOf(Book("再帰の庭", 3.2, 10, 2))) shouldBe false
    }

    "評価が 4.0 以上の本のレビュー件数を合計する" {
        totalReviewsOfHighlyRated(books) shouldBe 400
    }

    "本が 1 冊もなければ、合計は 0 で在庫切れもない" {
        totalReviewsOfHighlyRated(emptyList()) shouldBe 0
        hasOutOfStock(emptyList()) shouldBe false
    }

    "渡した条件に合う本のレビュー件数だけを合計する" {
        // #region total-reviews-use
        totalReviews(books) { it.rating >= 4.0 } shouldBe 400
        totalReviews(books) { it.stock == 0 } shouldBe 45
        totalReviews(books) { true } shouldBe 455
        // #endregion
    }
})
