module Ch05.Design
  ( Item (..)
  , estimate
  , memberDiscount
  , coupon
  , applyRules
  , titled
  , upTo
  , search
  ) where

import Control.Arrow ((>>>))
import Data.List (isInfixOf)

-- #region item
data Item = Item {title :: String, price :: Int}
-- #endregion

-- #region estimate
estimate :: (String -> Int) -> String -> Int -> Int
estimate findPrice name quantity = findPrice name * quantity
-- #endregion

-- #region rules
memberDiscount :: Int -> Int
memberDiscount amount = amount * 90 `div` 100

coupon :: Int -> Int -> Int
coupon discount amount = max 0 (amount - discount)

applyRules :: [Int -> Int] -> Int -> Int
applyRules = foldr (>>>) id
-- #endregion

-- #region search
titled :: String -> Item -> Bool
titled keyword = isInfixOf keyword . title

upTo :: Int -> Item -> Bool
upTo limit = (<= limit) . price

search :: [Item -> Bool] -> [Item] -> [Item]
search conditions = filter (\item -> all ($ item) conditions)
-- #endregion
