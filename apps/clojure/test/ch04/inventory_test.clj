(ns ch04.inventory-test
  (:require [ch04.inventory :refer [count-by-tag expensive-titles-by-publisher price-range]]
            [clojure.test :refer [deftest is testing]]))

;; #region book
(def books
  [{:title "ラムダの森" :publisher "青葉書房" :price 2800 :stock 3 :tags ["Java" "入門"]}
   {:title "再帰の庭" :publisher "山吹社" :price 3600 :stock 0 :tags ["理論" "Haskell"]}
   {:title "関数合成のレシピ" :publisher "青葉書房" :price 3200 :stock 5 :tags ["Java" "設計"]}
   {:title "はじめてのラムダ式" :publisher "若草出版" :price 2200 :stock 8 :tags ["Java" "入門"]}
   {:title "型と証明" :publisher "山吹社" :price 5200 :stock 1 :tags ["理論"]}])
;; #endregion

(deftest count-by-tag-test
  (testing "タグごとに本の数を数える"
    (is (= {"Haskell" 1 "Java" 3 "入門" 2 "理論" 2 "設計" 1}
           (count-by-tag books)))))

(deftest expensive-titles-by-publisher-test
  (testing "3,000 円以上の書名を出版社ごとに集める。該当がない出版社も残す"
    (is (= {"山吹社" ["再帰の庭" "型と証明"]
            "若草出版" []
            "青葉書房" ["関数合成のレシピ"]}
           (expensive-titles-by-publisher books)))))

(deftest price-range-test
  (testing "最安値と最高値を同時に求める"
    (is (= {:lowest 2200 :highest 5200} (price-range books)))
    (is (nil? (price-range [])))))
