module Ch02.Catalog
  ( containing
  , describeFirst
  , joinLabels
  ) where

import Data.List (find, intercalate, isInfixOf, isPrefixOf)

-- #region containing
containing :: String -> String -> Bool
containing = isInfixOf
-- #endregion

-- #region describe-first
describeFirst :: String -> [String] -> String
describeFirst prefix =
  maybe "該当なし" ("見つかりました: " <>) . find (prefix `isPrefixOf`)
-- #endregion

-- #region join-labels
joinLabels :: [String] -> String
joinLabels = intercalate "、" . map (\title -> "『" <> title <> "』")
-- #endregion
