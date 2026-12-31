module Ch08.Recursion
  ( balance
  , fewest
  ) where

import Data.Map.Lazy ((!))
import Data.Map.Lazy qualified as Map

-- #region balance
balance :: [Int] -> Int
balance = foldl' (+) 0
-- #endregion

-- #region fewest
cards :: [Int]
cards = [400, 300, 100]

fewest :: Int -> Int
fewest amount = table ! amount
  where
    table = Map.fromList [(rest, solve rest) | rest <- [0, 100 .. amount]]
    solve 0 = 0
    solve rest = 1 + minimum [table ! (rest - card) | card <- cards, card <= rest]
-- #endregion
