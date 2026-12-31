(ns ch10.lookup-test
  (:require [ch10.lookup :refer [all-titles title-of validate]]
            [clojure.test :refer [deftest is testing]]))

;; #region source
(def titles {"9780000000002" "ラムダの森" "9780000000019" "再帰の庭"})

(defn find-title [isbn]
  (if-let [title (titles isbn)]
    {:ok title}
    {:error :not-found :input isbn}))
;; #endregion

(deftest title-of-test
  (testing "失敗したら、その先の処理を飛ばす"
    ;; #region title-of-use
    (is (= {:ok "ラムダの森"} (title-of find-title "978-0-00-000000-2")))
    (is (= {:error :not-found :input "9780000000026"} (title-of find-title "9780000000026")))
    (is (= {:error :invalid-isbn :input "978"} (title-of find-title "978")))
    ;; #endregion
    (is (:error (validate "9780000000001")))))

(deftest all-titles-test
  (testing "すべて成功したときだけ、リストを返す"
    ;; #region all-titles-use
    (is (= {:ok ["ラムダの森" "再帰の庭"]}
           (all-titles find-title ["9780000000002" "9780000000019"])))
    (is (= {:error :not-found :input "9780000000026"}
           (all-titles find-title ["9780000000002" "9780000000026" "978"])))
    ;; #endregion
    ))
