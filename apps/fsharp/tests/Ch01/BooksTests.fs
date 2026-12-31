module Ch01.BooksTests

open Ch01.Books
open Xunit

let private book title rating reviewCount stock =
    { Title = title
      Rating = rating
      ReviewCount = reviewCount
      Stock = stock }

let private books =
    [ book "はじめてのラムダ式" 4.5 120 3
      book "ストリームの歩き方" 3.8 45 0
      book "関数合成のレシピ" 4.0 80 5
      book "再帰の庭" 3.2 10 2
      book "遅延評価の夜明け" 4.7 200 1 ]

[<Fact>]
let ``在庫が 0 の本が 1 冊でもあれば true を返す`` () = Assert.True(hasOutOfStock books)

[<Fact>]
let ``すべての本に在庫があれば false を返す`` () =
    Assert.False(hasOutOfStock [ book "再帰の庭" 3.2 10 2 ])

[<Fact>]
let ``評価が 4_0 以上の本のレビュー件数を合計する`` () =
    Assert.Equal(400, totalReviewsOfHighlyRated books)

[<Fact>]
let ``本が 1 冊もなければ、合計は 0 で在庫切れもない`` () =
    Assert.Equal(0, totalReviewsOfHighlyRated [])
    Assert.False(hasOutOfStock [])

[<Fact>]
let ``渡した条件に合う本のレビュー件数だけを合計する`` () =
    // #region total-reviews-use
    Assert.Equal(400, books |> totalReviews (fun book -> book.Rating >= 4.0))
    Assert.Equal(45, books |> totalReviews (fun book -> book.Stock = 0))
    Assert.Equal(455, books |> totalReviews (fun _ -> true))
    // #endregion
