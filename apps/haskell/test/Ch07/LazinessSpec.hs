module Ch07.LazinessSpec (spec) where

import Ch07.Laziness
import Test.Hspec

spec :: Spec
spec = do
  it "おすすめは、見るまで準備しない" $ do
    -- #region page-use
    let page = bookPage (\_ -> error "おすすめを準備した") "ラムダの森"
    title page `shouldBe` "ラムダの森"

    recommendations (bookPage (const ["再帰の庭"]) "ラムダの森") `shouldBe` ["再帰の庭"]
    -- #endregion

  it "在庫がなければ、配送先を照会しない" $ do
    -- #region ship-use
    canShip False (error "配送先を照会した") `shouldBe` False
    -- #endregion
    canShip True True `shouldBe` True

  it "無限に続く配本日から、必要な分だけ取り出す" $ do
    -- #region deliveries-use
    let days = deliveries 1 14
    take 3 days `shouldBe` [1, 15, 29]
    length (takeWhile (<= 60) days) `shouldBe` 5
    -- #endregion
