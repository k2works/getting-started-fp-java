module Ch11.Refactoring
  ( Item (..)
  , Sale (..)
  , weeksUntil
  , totalsByStore
  , pairs
  ) where

import Data.List (tails)
import Data.Map.Strict qualified as Map

-- #region data
data Item = Item {title :: String, price :: Int}

data Sale = Sale {store :: String, amount :: Int}
-- #endregion

-- #region weeks
weeksUntil :: Int -> Int -> Int
weeksUntil budget = length . takeWhile (> budget) . iterate (\current -> current * 90 `div` 100)
-- #endregion

-- #region totals
totalsByStore :: [Sale] -> Map.Map String Int
totalsByStore sales = Map.fromListWith (+) [(store sale, amount sale) | sale <- sales]
-- #endregion

-- #region pairs
pairs :: Int -> [Item] -> [(String, String)]
pairs total items =
  [ (title first, title second)
  | first : rest <- tails items
  , second <- rest
  , price first + price second == total
  ]
-- #endregion
