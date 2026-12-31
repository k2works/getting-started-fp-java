package ch01

import org.scalatest.funsuite.AnyFunSuite
import ch01.Books.*

class BooksSpec extends AnyFunSuite:
  private val books = List(
    Book("はじめてのラムダ式", 4.5, 120, 3),
    Book("ストリームの歩き方", 3.8, 45, 0),
    Book("関数合成のレシピ", 4.0, 80, 5),
    Book("再帰の庭", 3.2, 10, 2),
    Book("遅延評価の夜明け", 4.7, 200, 1)
  )

  test("在庫が 0 の本が 1 冊でもあれば true を返す"):
    assert(hasOutOfStock(books))

  test("すべての本に在庫があれば false を返す"):
    assert(!hasOutOfStock(List(Book("再帰の庭", 3.2, 10, 2))))

  test("評価が 4.0 以上の本のレビュー件数を合計する"):
    assert(totalReviewsOfHighlyRated(books) == 400)

  test("本が 1 冊もなければ、合計は 0 で在庫切れもない"):
    assert(totalReviewsOfHighlyRated(Nil) == 0)
    assert(!hasOutOfStock(Nil))

  test("渡した条件に合う本のレビュー件数だけを合計する"):
    // #region total-reviews-use
    assert(totalReviews(books)(_.rating >= 4.0) == 400)
    assert(totalReviews(books)(_.stock == 0) == 45)
    assert(totalReviews(books)(_ => true) == 455)
    // #endregion
