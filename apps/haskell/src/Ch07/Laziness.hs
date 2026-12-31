module Ch07.Laziness
  ( BookPage (..)
  , bookPage
  , canShip
  , deliveries
  ) where

-- #region page
data BookPage = BookPage {title :: String, recommendations :: [String]}

bookPage :: (String -> [String]) -> String -> BookPage
bookPage recommend name = BookPage {title = name, recommendations = recommend name}
-- #endregion

-- #region ship
canShip :: Bool -> Bool -> Bool
canShip inStock deliverable = inStock && deliverable
-- #endregion

-- #region deliveries
deliveries :: Int -> Int -> [Int]
deliveries first interval = iterate (+ interval) first
-- #endregion
