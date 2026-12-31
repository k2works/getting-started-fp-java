(ns ch08.recursion-test
  (:require [ch08.recursion :refer [balance fewest]]
            [clojure.test :refer [deftest is testing]]))

(deftest balance-test
  (testing "100 万件の履歴でも、残高を求められる"
    ;; #region balance-use
    (is (= 3200 (balance [5000 -2800 1000])))
    (is (= 3000000 (balance (repeat 1000000 3))))
    ;; #endregion
    (is (= 0 (balance [])))))

(deftest fewest-test
  (testing "図書カードの最少の枚数を求める"
    ;; #region fewest-use
    (is (= 2 (fewest 600)))
    (is (= 125 (fewest 50000)))
    ;; #endregion
    (is (= 0 (fewest 0)))))
