package ch02

import org.scalatest.funsuite.AnyFunSuite
import ch02.Catalog.*

class CatalogSpec extends AnyFunSuite:
  private val titles = List("ラムダの森", "再帰の庭", "関数合成のレシピ", "はじめてのラムダ式", "型と証明")

  test("キーワードから条件を作る"):
    // #region containing-use
    assert(titles.filter(containing("ラムダ")) == List("ラムダの森", "はじめてのラムダ式"))
    assert(titles.filter(containing("再帰")) == List("再帰の庭"))
    // #endregion

  test("最初に見つかった書名を知らせる"):
    assert(describeFirst(titles, "再帰") == "見つかりました: 再帰の庭")

  test("見つからなければ、その旨を知らせる"):
    assert(describeFirst(titles, "圏論") == "該当なし")

  test("囲んだ書名を読点でつなぐ"):
    assert(joinLabels(List("ラムダの森", "再帰の庭", "型と証明")) == "『ラムダの森』、『再帰の庭』、『型と証明』")
    assert(joinLabels(Nil) == "")
