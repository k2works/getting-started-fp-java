package ch05

import org.scalatest.funsuite.AnyFunSuite
import ch05.Design.*

class DesignSpec extends AnyFunSuite:
  private val items = List(Item("ラムダの森", 2800), Item("はじめてのラムダ式", 2200), Item("型と証明", 5200))

  test("価格の取得方法を渡して見積もる"):
    // #region estimate-use
    assert(estimate("ラムダの森", 3)(_ => 1000) == 3000)

    val prices = Map("ラムダの森" -> 2800, "型と証明" -> 5200)
    assert(estimate("型と証明", 2)(prices) == 10400)
    // #endregion

  test("規則は渡した順に重なる"):
    // #region rules-use
    assert(applyRules(2800)(memberDiscount, coupon(500)) == 2020)
    assert(applyRules(2800)(coupon(500), memberDiscount) == 2070)
    // #endregion
    assert(applyRules(2800)() == 2800)
    assert(applyRules(300)(coupon(500)) == 0)

  test("条件を並べて商品を探す"):
    // #region search-use
    val found = search(items)(titled("ラムダ"), upTo(2500))
    assert(found.map(_.title) == List("はじめてのラムダ式"))
    // #endregion
    assert(search(items)() == items)
