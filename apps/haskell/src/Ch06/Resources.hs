module Ch06.Resources
  ( Sale (..)
  , writeSales
  , opened
  , reserve
  ) where

import Control.Concurrent.STM (STM, TVar, modifyTVar', readTVar)
import Control.Exception (bracket_)
import Control.Monad (when)
import Data.IORef (IORef, modifyIORef)
import System.IO (IOMode (WriteMode), hPutStrLn, withFile)

data Sale = Sale {title :: String, amount :: Int}

-- #region write-sales
writeSales :: FilePath -> [Sale] -> IO ()
writeSales file sales =
  withFile file WriteMode $ \handle ->
    mapM_ (hPutStrLn handle . toLine) sales
  where
    toLine sale = title sale <> "," <> show (amount sale)
-- #endregion

-- #region around
opened :: IORef [String] -> IO a -> IO a
opened logs = bracket_ (record "開店") (record "閉店")
  where
    record message = modifyIORef logs (<> [message])
-- #endregion

-- #region reserve
reserve :: TVar Int -> Int -> STM Bool
reserve stock quantity = do
  remaining <- readTVar stock
  let enough = remaining >= quantity
  when enough $ modifyTVar' stock (subtract quantity)
  pure enough
-- #endregion
