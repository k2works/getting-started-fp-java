package ch11

import org.scalatest.funsuite.AnyFunSuite
import ch11.Refactoring.*

class RefactoringSpec extends AnyFunSuite:
  private val items =
    List(Item("ラムダの森", 2800), Item("再帰の庭", 2200), Item("遅延の海", 1800), Item("合成の丘", 3200))

  test("予算に収まる週を求める"):
    // #region weeks-use
    assert(weeksUntil(budget = 2000, price = 2800) == 4)
    // #endregion
    assert(weeksUntil(2800, 2800) == 0)

  test("店ごとの売上を合計する"):
    // #region totals-use
    val sales = List(Sale("駅前店", 2800), Sale("港町店", 2200), Sale("港町店", 2800))
    assert(totalsByStore(sales) == Map("駅前店" -> 2800, "港町店" -> 5000))
    // #endregion

  test("ちょうどの金額になる 2 冊の組を探す"):
    // #region pairs-use
    assert(pairs(items, 5000) == List(("ラムダの森", "再帰の庭"), ("遅延の海", "合成の丘")))
    // #endregion
    assert(pairs(items, 3600).isEmpty)
