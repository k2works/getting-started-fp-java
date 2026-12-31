package ch08

import org.scalatest.funsuite.AnyFunSuite
import ch08.Recursion.*

class RecursionSpec extends AnyFunSuite:
  test("100 万件の履歴でも、残高を求められる"):
    // #region balance-use
    assert(balance(List(5000, -2800, 1000)) == 3200)
    assert(balance(List.fill(1_000_000)(3)) == 3_000_000)
    // #endregion
    assert(balance(Nil) == 0)

  test("図書カードの最少の枚数を求める"):
    // #region fewest-use
    assert(fewest(600) == 2)
    assert(fewest(50_000) == 125)
    // #endregion
    assert(fewest(0) == 0)
