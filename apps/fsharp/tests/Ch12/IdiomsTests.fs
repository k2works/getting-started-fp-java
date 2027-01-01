module Ch12.IdiomsTests

open Ch12.Idioms
open Xunit

let private book title price rating stock =
    { Title = title
      Price = price
      Rating = rating
      Stock = stock }

[<Fact>]
let ``在庫のある高評価の本を、高い順に 2 冊まで選ぶ`` () =
    // #region featured-use
    let books =
        [ book "再帰の庭" 2200 4.1 3
          book "ラムダの森" 2800 4.6 5
          book "遅延の海" 3600 4.5 0
          book "合成の丘" 3200 4.8 9
          book "型と証明" 3400 3.9 4 ]

    Assert.Equal<string list>([ "合成の丘"; "ラムダの森" ], featured books)
// #endregion

[<Fact>]
let ``捕捉した変数を後から変えると、結果が変わる`` () =
    // #region capture-use
    Assert.Equal(500, discountLater 1000)
// #endregion
