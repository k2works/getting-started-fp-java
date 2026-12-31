module Ch03.BookshelfTests

open Ch03.Bookshelf
open Xunit

let private book title author category price year =
    { Title = title
      Author = author
      Category = category
      Price = price
      Year = year }

let private books =
    [ book "ラムダの森" "Aoki" "入門" 2800 2024
      book "再帰の庭" "Chiba" "理論" 3600 2021
      book "関数合成のレシピ" "Baba" "実践" 3200 2025
      book "はじめてのラムダ式" "Aoki" "入門" 2200 2026
      book "型と証明" "Chiba" "理論" 5200 2023 ]

[<Fact>]
let ``検査数字が合う 13 桁の番号を正しいと判定する`` () =
    Assert.True(isValidIsbn "978-4-9999-9999-6")

[<Fact>]
let ``1 桁の誤り、桁数の不足、空文字列を誤りと判定する`` () =
    Assert.False(isValidIsbn "978-4-9999-9998-6")
    Assert.False(isValidIsbn "978-4-9999-9999")
    Assert.False(isValidIsbn "")

[<Fact>]
let ``著者の順に並べ、同じ著者の本は新しい順に並べる`` () =
    Assert.Equal<string list>(
        [ "はじめてのラムダ式"; "ラムダの森"; "関数合成のレシピ"; "型と証明"; "再帰の庭" ],
        books |> sortByAuthorThenNewest |> List.map _.Title
    )

[<Fact>]
let ``分類ごとに書名をまとめる`` () =
    let expected =
        Map.ofList
            [ "入門", [ "ラムダの森"; "はじめてのラムダ式" ]
              "実践", [ "関数合成のレシピ" ]
              "理論", [ "再帰の庭"; "型と証明" ] ]

    Assert.Equal<Map<string, string list>>(expected, titlesByCategory books)
