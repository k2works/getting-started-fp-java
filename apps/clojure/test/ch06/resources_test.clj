(ns ch06.resources-test
  (:require [ch06.resources :refer [opened reserve! write-sales]]
            [clojure.string :as str]
            [clojure.test :refer [deftest is testing]])
  (:import (java.io File)))

(deftest write-sales-test
  (testing "売上を 1 行ずつ書き出す"
    (let [file (File/createTempFile "sales" ".csv")]
      (write-sales file [{:title "ラムダの森" :amount 2800}
                         {:title "型と証明" :amount 5200}])
      (is (= ["ラムダの森,2800" "型と証明,5200"] (str/split-lines (slurp file))))
      (.delete file))))

(deftest opened-test
  (testing "例外が起きても、閉店を記録する"
    ;; #region around-use
    (let [log (atom [])]
      (opened log #(swap! log conj "販売"))
      (is (thrown-with-msg? IllegalStateException #"停電"
                            (opened log #(throw (IllegalStateException. "停電")))))
      (is (= ["開店" "販売" "閉店" "開店" "閉店"] @log)))
    ;; #endregion
    ))

(deftest reserve-test
  (testing "100 人が同時に注文しても、在庫の 10 冊より多くは引き当てない"
    (let [stock (ref 10)
          orders (doall (repeatedly 100 #(future (reserve! stock 1))))]
      (is (= 10 (count (filter deref orders))))
      (is (zero? @stock)))))
