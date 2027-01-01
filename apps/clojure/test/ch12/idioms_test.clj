(ns ch12.idioms-test
  (:require [ch12.idioms :refer [discount-later discount-with-atom featured]]
            [clojure.test :refer [deftest is testing]]))

(deftest featured-test
  (testing "在庫のある高評価の本を、高い順に 2 冊まで選ぶ"
    ;; #region featured-use
    (is (= ["合成の丘" "ラムダの森"]
           (featured [{:title "再帰の庭" :price 2200 :rating 4.1 :stock 3}
                      {:title "ラムダの森" :price 2800 :rating 4.6 :stock 5}
                      {:title "遅延の海" :price 3600 :rating 4.5 :stock 0}
                      {:title "合成の丘" :price 3200 :rating 4.8 :stock 9}
                      {:title "型と証明" :price 3400 :rating 3.9 :stock 4}])))
    ;; #endregion
    ))

(deftest capture-test
  (testing "同じ名前を付け直しても、捕捉した値は変わらない"
    ;; #region capture-use
    (is (= {:rate 50 :discounted 900} (discount-later 1000)))
    ;; #endregion
    )
  (testing "atom を捕捉すると、後からの変更が見える"
    ;; #region atom-use
    (is (= 500 (discount-with-atom 1000)))
    ;; #endregion
    ))
