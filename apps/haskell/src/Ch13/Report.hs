module Ch13.Report
  ( Sale (..)
  , Report (..)
  , parse
  , summarize
  , render
  ) where

import Data.Either (partitionEithers)
import Data.List (sortOn)
import Data.Map.Strict qualified as Map
import Data.Ord (Down (..))
import Text.Read (readMaybe)

-- #region parse
data Sale = Sale {store :: String, amount :: Int}
  deriving (Eq, Show)

parse :: String -> Either String Sale
parse line = case splitOn ',' line of
  [name, _, quantity, price] ->
    maybe (Left ("数値ではありません: " ++ line)) (Right . Sale name) $
      (*) <$> readMaybe quantity <*> readMaybe price
  _ -> Left ("列の数が違います: " ++ line)

splitOn :: Char -> String -> [String]
splitOn separator text = case break (== separator) text of
  (column, _ : rest) -> column : splitOn separator rest
  (column, []) -> [column]
-- #endregion

-- #region summarize
data Report = Report {totals :: [(String, Int)], failures :: [String]}
  deriving (Eq, Show)

summarize :: [String] -> Report
summarize input = Report (sortOn ranking (Map.toList byStore)) errors
  where
    (errors, sales) = partitionEithers (map parse input)
    byStore = Map.fromListWith (+) [(store sale, amount sale) | sale <- sales]
    ranking (name, total) = (Down total, name)
-- #endregion

-- #region render
render :: Report -> [String]
render report =
  ["売上レポート"]
    ++ [name ++ ": " ++ show total ++ " 円" | (name, total) <- totals report]
    ++ [ "合計: " ++ show (sum (map snd (totals report))) ++ " 円"
       , "読めなかった行: " ++ show (length (failures report))
       ]
-- #endregion
