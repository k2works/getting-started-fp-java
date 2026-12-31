(ns ch03.bookshelf-test
  (:require [ch03.bookshelf :refer [sort-by-author-then-newest titles-by-category valid-isbn?]]
            [clojure.test :refer [deftest is testing]]))

;; #region book
(def books
  [{:title "ラムダの森" :author "Aoki" :category "入門" :price 2800 :year 2024}
   {:title "再帰の庭" :author "Chiba" :category "理論" :price 3600 :year 2021}
   {:title "関数合成のレシピ" :author "Baba" :category "実践" :price 3200 :year 2025}
   {:title "はじめてのラムダ式" :author "Aoki" :category "入門" :price 2200 :year 2026}
   {:title "型と証明" :author "Chiba" :category "理論" :price 5200 :year 2023}])
;; #endregion

(deftest valid-isbn-test
  (testing "検査数字が合う 13 桁の番号を正しいと判定する"
    (is (valid-isbn? "978-4-9999-9999-6")))
  (testing "1 桁の誤り、桁数の不足、空文字列を誤りと判定する"
    (is (not (valid-isbn? "978-4-9999-9998-6")))
    (is (not (valid-isbn? "978-4-9999-9999")))
    (is (not (valid-isbn? "")))))

(deftest sort-by-author-then-newest-test
  (testing "著者の順に並べ、同じ著者の本は新しい順に並べる"
    (is (= ["はじめてのラムダ式" "ラムダの森" "関数合成のレシピ" "型と証明" "再帰の庭"]
           (map :title (sort-by-author-then-newest books))))))

(deftest titles-by-category-test
  (testing "分類ごとに書名をまとめる"
    (is (= {"入門" ["ラムダの森" "はじめてのラムダ式"]
            "実践" ["関数合成のレシピ"]
            "理論" ["再帰の庭" "型と証明"]}
           (titles-by-category books)))))
