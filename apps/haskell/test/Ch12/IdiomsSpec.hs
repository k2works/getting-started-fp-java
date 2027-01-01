module Ch12.IdiomsSpec (spec) where

import Ch12.Idioms
import Test.Hspec

spec :: Spec
spec = do
  it "在庫のある高評価の本を、高い順に 2 冊まで選ぶ" $ do
    -- #region featured-use
    let books =
          [ Book "再帰の庭" 2200 4.1 3
          , Book "ラムダの森" 2800 4.6 5
          , Book "遅延の海" 3600 4.5 0
          , Book "合成の丘" 3200 4.8 9
          , Book "型と証明" 3400 3.9 4
          ]
    featured books `shouldBe` ["合成の丘", "ラムダの森"]
    -- #endregion

  it "違う割引率は、違う引数として渡す" $ do
    -- #region capture-use
    discountLater 1000 `shouldBe` (900, 500)
    -- #endregion
