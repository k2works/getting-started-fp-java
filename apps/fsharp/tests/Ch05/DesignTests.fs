module Ch05.DesignTests

open Ch05.Design
open Xunit

let private items =
    [ { Title = "ラムダの森"; Price = 2800 }
      { Title = "はじめてのラムダ式"
        Price = 2200 }
      { Title = "型と証明"; Price = 5200 } ]

[<Fact>]
let ``価格の取得方法を渡して見積もる`` () =
    // #region estimate-use
    Assert.Equal(3000, estimate (fun _ -> 1000) "ラムダの森" 3)

    let prices = Map.ofList [ "ラムダの森", 2800; "型と証明", 5200 ]
    Assert.Equal(10400, estimate (fun title -> prices[title]) "型と証明" 2)
    // #endregion

[<Fact>]
let ``規則は渡した順に重なる`` () =
    // #region rules-use
    Assert.Equal(2020, 2800 |> (memberDiscount >> coupon 500))
    Assert.Equal(2070, 2800 |> (coupon 500 >> memberDiscount))
    Assert.Equal(2020, 2800 |> applyRules [ memberDiscount; coupon 500 ])
    // #endregion
    Assert.Equal(2800, 2800 |> applyRules [])
    Assert.Equal(0, 300 |> applyRules [ coupon 500 ])

[<Fact>]
let ``条件を並べて商品を探す`` () =
    // #region search-use
    let found = items |> search [ titled "ラムダ"; upTo 2500 ]
    Assert.Equal<string list>([ "はじめてのラムダ式" ], found |> List.map _.Title)
    // #endregion
    Assert.Equal<Item list>(items, items |> search [])
