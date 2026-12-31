module Ch01.BooksSpec (spec) where

import Ch01.Books
import Test.Hspec

books :: [Book]
books =
  [ Book "はじめてのラムダ式" 4.5 120 3
  , Book "ストリームの歩き方" 3.8 45 0
  , Book "関数合成のレシピ" 4.0 80 5
  , Book "再帰の庭" 3.2 10 2
  , Book "遅延評価の夜明け" 4.7 200 1
  ]

spec :: Spec
spec = do
  it "在庫が 0 の本が 1 冊でもあれば True を返す" $
    hasOutOfStock books `shouldBe` True

  it "すべての本に在庫があれば False を返す" $
    hasOutOfStock [Book "再帰の庭" 3.2 10 2] `shouldBe` False

  it "評価が 4.0 以上の本のレビュー件数を合計する" $
    totalReviewsOfHighlyRated books `shouldBe` 400

  it "本が 1 冊もなければ、合計は 0 で在庫切れもない" $ do
    totalReviewsOfHighlyRated [] `shouldBe` 0
    hasOutOfStock [] `shouldBe` False

  it "渡した条件に合う本のレビュー件数だけを合計する" $ do
    -- #region total-reviews-use
    totalReviews ((>= 4.0) . rating) books `shouldBe` 400
    totalReviews ((== 0) . stock) books `shouldBe` 45
    totalReviews (const True) books `shouldBe` 455
    -- #endregion
