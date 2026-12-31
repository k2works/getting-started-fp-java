module Ch03.BookshelfSpec (spec) where

import Ch03.Bookshelf
import Data.Map.Strict qualified as Map
import Test.Hspec

books :: [Book]
books =
  [ Book "ラムダの森" "Aoki" "入門" 2800 2024
  , Book "再帰の庭" "Chiba" "理論" 3600 2021
  , Book "関数合成のレシピ" "Baba" "実践" 3200 2025
  , Book "はじめてのラムダ式" "Aoki" "入門" 2200 2026
  , Book "型と証明" "Chiba" "理論" 5200 2023
  ]

spec :: Spec
spec = do
  it "検査数字が合う 13 桁の番号を正しいと判定する" $
    isValidIsbn "978-4-9999-9999-6" `shouldBe` True

  it "1 桁の誤り、桁数の不足、空文字列を誤りと判定する" $
    map isValidIsbn ["978-4-9999-9998-6", "978-4-9999-9999", ""] `shouldBe` [False, False, False]

  it "著者の順に並べ、同じ著者の本は新しい順に並べる" $
    map title (sortByAuthorThenNewest books)
      `shouldBe` ["はじめてのラムダ式", "ラムダの森", "関数合成のレシピ", "型と証明", "再帰の庭"]

  it "分類ごとに書名をまとめる" $
    titlesByCategory books
      `shouldBe` Map.fromList
                 [ ("入門", ["ラムダの森", "はじめてのラムダ式"])
                 , ("実践", ["関数合成のレシピ"])
                 , ("理論", ["再帰の庭", "型と証明"])
                 ]
