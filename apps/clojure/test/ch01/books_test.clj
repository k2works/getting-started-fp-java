(ns ch01.books-test
  (:require [ch01.books :refer [out-of-stock? total-reviews total-reviews-of-highly-rated]]
            [clojure.test :refer [deftest is testing]]))

;; #region book
(def books
  [{:title "はじめてのラムダ式" :rating 4.5 :review-count 120 :stock 3}
   {:title "ストリームの歩き方" :rating 3.8 :review-count 45 :stock 0}
   {:title "関数合成のレシピ" :rating 4.0 :review-count 80 :stock 5}
   {:title "再帰の庭" :rating 3.2 :review-count 10 :stock 2}
   {:title "遅延評価の夜明け" :rating 4.7 :review-count 200 :stock 1}])
;; #endregion

(deftest out-of-stock-test
  (testing "在庫が 0 の本が 1 冊でもあれば true を返す"
    (is (true? (out-of-stock? books))))
  (testing "すべての本に在庫があれば false を返す"
    (is (false? (out-of-stock? [{:title "再帰の庭" :rating 3.2 :review-count 10 :stock 2}])))))

(deftest total-reviews-of-highly-rated-test
  (testing "評価が 4.0 以上の本のレビュー件数を合計する"
    (is (= 400 (total-reviews-of-highly-rated books)))))

(deftest empty-books-test
  (testing "本が 1 冊もなければ、合計は 0 で在庫切れもない"
    (is (zero? (total-reviews-of-highly-rated [])))
    (is (false? (out-of-stock? [])))))

(deftest total-reviews-test
  (testing "渡した条件に合う本のレビュー件数だけを合計する"
    ;; #region total-reviews-use
    (is (= 400 (total-reviews #(>= (:rating %) 4.0) books)))
    (is (= 45 (total-reviews #(zero? (:stock %)) books)))
    (is (= 455 (total-reviews (constantly true) books)))
    ;; #endregion
    ))
