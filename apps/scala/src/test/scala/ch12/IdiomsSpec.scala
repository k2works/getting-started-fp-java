package ch12

import org.scalatest.funsuite.AnyFunSuite
import ch12.Idioms.*

class IdiomsSpec extends AnyFunSuite:
  test("在庫のある高評価の本を、高い順に 2 冊まで選ぶ"):
    // #region featured-use
    val books = List(
      Book("再帰の庭", 2200, 4.1, 3),
      Book("ラムダの森", 2800, 4.6, 5),
      Book("遅延の海", 3600, 4.5, 0),
      Book("合成の丘", 3200, 4.8, 9),
      Book("型と証明", 3400, 3.9, 4)
    )
    assert(featured(books) == List("合成の丘", "ラムダの森"))
    // #endregion

  test("捕捉した変数を後から変えると、結果が変わる"):
    // #region capture-use
    assert(discountLater(1000) == 500)
    // #endregion
