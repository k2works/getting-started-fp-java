module Ch11.RefactoringTests

open Ch11.Refactoring
open Xunit

let private items =
    [ { Title = "ラムダの森"; Price = 2800 }
      { Title = "再帰の庭"; Price = 2200 }
      { Title = "遅延の海"; Price = 1800 }
      { Title = "合成の丘"; Price = 3200 } ]

[<Fact>]
let ``予算に収まる週を求める`` () =
    // #region weeks-use
    Assert.Equal(4, 2800 |> weeksUntil 2000)
    // #endregion
    Assert.Equal(0, 2800 |> weeksUntil 2800)

[<Fact>]
let ``店ごとの売上を合計する`` () =
    // #region totals-use
    let sales =
        [ { Store = "駅前店"; Amount = 2800 }
          { Store = "港町店"; Amount = 2200 }
          { Store = "港町店"; Amount = 2800 } ]

    Assert.Equal<Map<string, int>>(Map.ofList [ "駅前店", 2800; "港町店", 5000 ], totalsByStore sales)
// #endregion

[<Fact>]
let ``ちょうどの金額になる 2 冊の組を探す`` () =
    // #region pairs-use
    Assert.Equal<(string * string) list>([ "ラムダの森", "再帰の庭"; "遅延の海", "合成の丘" ], items |> pairs 5000)
    // #endregion
    Assert.Empty(items |> pairs 3600)
