module Ch13.ReportSpec (spec) where

import Ch13.Report
import Test.Hspec

-- #region lines
input :: [String]
input =
  [ "駅前店,ラムダの森,2,2800"
  , "港町店,再帰の庭,1,2200"
  , "港町店,ラムダの森"
  , "港町店,合成の丘,2,3200"
  , "駅前店,遅延の海,二,1800"
  ]
-- #endregion

spec :: Spec
spec = do
  it "1 行を売上に変える" $ do
    -- #region parse-use
    parse "駅前店,ラムダの森,2,2800" `shouldBe` Right (Sale "駅前店" 5600)
    parse "駅前店,遅延の海,二,1800" `shouldBe` Left "数値ではありません: 駅前店,遅延の海,二,1800"
    -- #endregion

  it "店ごとの売上と、読めなかった行をまとめる" $ do
    -- #region summarize-use
    summarize input
      `shouldBe` Report
        { totals = [("港町店", 8600), ("駅前店", 5600)]
        , failures = ["列の数が違います: 港町店,ラムダの森", "数値ではありません: 駅前店,遅延の海,二,1800"]
        }
    -- #endregion
    totals (summarize ["C 店,型と証明,1,1000", "A 店,型と証明,1,1000"])
      `shouldBe` [("A 店", 1000), ("C 店", 1000)]

  it "レポートを文章にする" $ do
    -- #region render-use
    render (summarize input)
      `shouldBe` ["売上レポート", "港町店: 8600 円", "駅前店: 5600 円", "合計: 14200 円", "読めなかった行: 2"]
    -- #endregion
