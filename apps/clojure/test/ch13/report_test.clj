(ns ch13.report-test
  (:require [ch13.report :refer [parse render summarize]]
            [clojure.test :refer [deftest is testing]]))

;; #region lines
(def lines
  ["駅前店,ラムダの森,2,2800"
   "港町店,再帰の庭,1,2200"
   "港町店,ラムダの森"
   "港町店,合成の丘,2,3200"
   "駅前店,遅延の海,二,1800"])
;; #endregion

(deftest parse-test
  (testing "1 行を売上に変える"
    ;; #region parse-use
    (is (= {:store "駅前店" :amount 5600} (parse "駅前店,ラムダの森,2,2800")))
    (is (= {:error "数値ではありません: 駅前店,遅延の海,二,1800"} (parse "駅前店,遅延の海,二,1800")))
    ;; #endregion
    ))

(deftest summarize-test
  (testing "店ごとの売上と、読めなかった行をまとめる"
    ;; #region summarize-use
    (is (= {:totals [["港町店" 8600] ["駅前店" 5600]]
            :failures ["列の数が違います: 港町店,ラムダの森" "数値ではありません: 駅前店,遅延の海,二,1800"]}
           (summarize lines)))
    ;; #endregion
    (is (= [["A 店" 1000] ["C 店" 1000]]
           (:totals (summarize ["C 店,型と証明,1,1000" "A 店,型と証明,1,1000"]))))))

(deftest render-test
  (testing "レポートを文章にする"
    ;; #region render-use
    (is (= ["売上レポート" "港町店: 8600 円" "駅前店: 5600 円" "合計: 14200 円" "読めなかった行: 2"]
           (render (summarize lines))))
    ;; #endregion
    ))
