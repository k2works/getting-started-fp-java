module Ch09.ShoppingSpec (spec) where

import Ch09.Shopping
import Control.Concurrent.STM
import Data.Map.Strict ((!))
import Data.Map.Strict qualified as Map
import System.Timeout (timeout)
import Test.Hspec

-- #region quotes
quotes :: Map.Map String Quote
quotes =
  Map.fromList
    [ (store quote, quote)
    | quote <-
        [ Quote "駅前店" 2800 True
        , Quote "港町店" 2650 True
        , Quote "丘の上店" 2300 False
        ]
    ]
-- #endregion

spec :: Spec
spec = do
  it "在庫のある店から、最も安い店を選ぶ" $ do
    -- #region cheapest-use
    fmap store (cheapest (quotes !) (Map.keys quotes)) `shouldBe` Just "港町店"
    -- #endregion
    cheapest (quotes !) ["丘の上店"] `shouldBe` Nothing

  it "すべての店への照会を、同時に進める" $ do
    -- #region concurrent-use
    started <- newTVarIO 0
    let inquire name = do
          atomically (modifyTVar' started (+ 1))
          atomically (readTVar started >>= check . (== Map.size quotes))
          pure (quotes ! name)

    best <- timeout 10000000 (cheapestConcurrently inquire (Map.keys quotes))
    fmap (fmap store) best `shouldBe` Just (Just "港町店")
    -- #endregion
