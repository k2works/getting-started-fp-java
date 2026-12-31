(ns ch05.design-test
  (:require [ch05.design :refer [apply-rules coupon estimate member-discount search titled up-to]]
            [clojure.test :refer [deftest is testing]]))

;; #region item
(def items
  [{:title "ラムダの森" :price 2800}
   {:title "はじめてのラムダ式" :price 2200}
   {:title "型と証明" :price 5200}])
;; #endregion

(deftest estimate-test
  (testing "価格の取得方法を渡して見積もる"
    ;; #region estimate-use
    (is (= 3000 (estimate (constantly 1000) "ラムダの森" 3)))
    (is (= 10400 (estimate {"ラムダの森" 2800 "型と証明" 5200} "型と証明" 2)))
    ;; #endregion
    ))

(deftest apply-rules-test
  (testing "規則は渡した順に重なる"
    ;; #region rules-use
    (is (= 2020 (apply-rules 2800 member-discount (coupon 500))))
    (is (= 2070 (apply-rules 2800 (coupon 500) member-discount)))
    ;; #endregion
    (is (= 2800 (apply-rules 2800)))
    (is (= 0 (apply-rules 300 (coupon 500))))))

(deftest search-test
  (testing "条件を並べて商品を探す"
    ;; #region search-use
    (is (= ["はじめてのラムダ式"]
           (map :title (search items (titled "ラムダ") (up-to 2500)))))
    ;; #endregion
    (is (= items (search items)))))
