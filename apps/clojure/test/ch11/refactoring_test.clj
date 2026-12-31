(ns ch11.refactoring-test
  (:require [ch11.refactoring :refer [pairs totals-by-store weeks-until]]
            [clojure.test :refer [deftest is testing]]))

(def items
  [{:title "ラムダの森" :price 2800}
   {:title "再帰の庭" :price 2200}
   {:title "遅延の海" :price 1800}
   {:title "合成の丘" :price 3200}])

(deftest weeks-until-test
  (testing "予算に収まる週を求める"
    ;; #region weeks-use
    (is (= 4 (weeks-until 2000 2800)))
    ;; #endregion
    (is (= 0 (weeks-until 2800 2800)))))

(deftest totals-by-store-test
  (testing "店ごとの売上を合計する"
    ;; #region totals-use
    (is (= {"駅前店" 2800 "港町店" 5000}
           (totals-by-store [{:store "駅前店" :amount 2800}
                             {:store "港町店" :amount 2200}
                             {:store "港町店" :amount 2800}])))
    ;; #endregion
    ))

(deftest pairs-test
  (testing "ちょうどの金額になる 2 冊の組を探す"
    ;; #region pairs-use
    (is (= [["ラムダの森" "再帰の庭"] ["遅延の海" "合成の丘"]] (pairs items 5000)))
    ;; #endregion
    (is (empty? (pairs items 3600)))))
