module Ch08.RecursionTests

open Ch08.Recursion
open Xunit

[<Fact>]
let ``100 万件の履歴でも、残高を求められる`` () =
    // #region balance-use
    Assert.Equal(3200L, balance [ 5000; -2800; 1000 ])
    Assert.Equal(3_000_000L, balance (List.replicate 1_000_000 3))
    // #endregion
    Assert.Equal(0L, balance [])

[<Fact>]
let ``図書カードの最少の枚数を求める`` () =
    // #region fewest-use
    Assert.Equal(2, fewest 600)
    Assert.Equal(125, fewest 50_000)
    // #endregion
    Assert.Equal(0, fewest 0)
