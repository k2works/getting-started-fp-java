(ns ch02.catalog-test
  (:require [ch02.catalog :refer [containing describe-first join-labels]]
            [clojure.test :refer [deftest is testing]]))

(def titles ["ラムダの森" "再帰の庭" "関数合成のレシピ" "はじめてのラムダ式" "型と証明"])

(deftest containing-test
  (testing "キーワードから条件を作る"
    ;; #region containing-use
    (is (= ["ラムダの森" "はじめてのラムダ式"] (filter (containing "ラムダ") titles)))
    (is (= ["再帰の庭"] (filter (containing "再帰") titles)))
    ;; #endregion
    ))

(deftest describe-first-test
  (testing "最初に見つかった書名を知らせる"
    (is (= "見つかりました: 再帰の庭" (describe-first "再帰" titles))))
  (testing "見つからなければ、その旨を知らせる"
    (is (= "該当なし" (describe-first "圏論" titles)))))

(deftest join-labels-test
  (testing "囲んだ書名を読点でつなぐ"
    (is (= "『ラムダの森』、『再帰の庭』、『型と証明』" (join-labels ["ラムダの森" "再帰の庭" "型と証明"])))
    (is (= "" (join-labels [])))))
