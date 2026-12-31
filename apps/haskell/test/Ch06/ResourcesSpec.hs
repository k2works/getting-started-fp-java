module Ch06.ResourcesSpec (spec) where

import Ch06.Resources
import Control.Concurrent (forkIO)
import Control.Concurrent.MVar (newEmptyMVar, putMVar, takeMVar)
import Control.Concurrent.STM (atomically, newTVarIO, readTVarIO)
import Control.Exception (ErrorCall (..), throwIO)
import Control.Monad (forM)
import Data.IORef (modifyIORef, newIORef, readIORef)
import System.Directory (getTemporaryDirectory, removeFile)
import System.IO (hClose, openTempFile)
import Test.Hspec

spec :: Spec
spec = do
  it "売上を 1 行ずつ書き出す" $ do
    directory <- getTemporaryDirectory
    (file, handle) <- openTempFile directory "sales.csv"
    hClose handle

    writeSales file [Sale "ラムダの森" 2800, Sale "型と証明" 5200]

    content <- readFile file
    lines content `shouldBe` ["ラムダの森,2800", "型と証明,5200"]
    removeFile file

  it "例外が起きても、閉店を記録する" $ do
    -- #region around-use
    logs <- newIORef []

    opened logs (modifyIORef logs (<> ["販売"]))
    opened logs (throwIO (ErrorCall "停電")) `shouldThrow` errorCall "停電"

    readIORef logs `shouldReturn` ["開店", "販売", "閉店", "開店", "閉店"]
    -- #endregion

  it "100 人が同時に注文しても、在庫の 10 冊より多くは引き当てない" $ do
    stock <- newTVarIO 10

    orders <- forM [1 .. 100 :: Int] $ \_ -> do
      result <- newEmptyMVar
      _ <- forkIO (atomically (reserve stock 1) >>= putMVar result)
      pure result
    accepted <- mapM takeMVar orders

    length (filter id accepted) `shouldBe` 10
    readTVarIO stock `shouldReturn` 0
