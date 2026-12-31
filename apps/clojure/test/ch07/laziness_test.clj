(ns ch07.laziness-test
  (:require [ch07.laziness :refer [book-page can-ship? deliveries]]
            [clojure.test :refer [deftest is testing]]))

(deftest book-page-test
  (testing "おすすめは、見るまで準備しない。準備は 1 回だけ"
    ;; #region page-use
    (let [loaded (atom 0)
          page (book-page "ラムダの森" (fn [] (swap! loaded inc) ["再帰の庭"]))]
      (is (= "ラムダの森" (:title page)))
      (is (= 0 @loaded))

      (is (= ["再帰の庭"] @(:recommendations page)))
      (is (= ["再帰の庭"] @(:recommendations page)))
      (is (= 1 @loaded)))
    ;; #endregion
    ))

(deftest can-ship-test
  (testing "在庫がなければ、配送先を照会しない"
    ;; #region ship-use
    (is (not (can-ship? (constantly false)
                        #(throw (ex-info "配送先を照会した" {})))))
    ;; #endregion
    (is (can-ship? (constantly true) (constantly true)))))

(deftest deliveries-test
  (testing "無限に続く配本日から、必要な分だけ取り出す"
    ;; #region deliveries-use
    (let [days (deliveries 1 14)]
      (is (= [1 15 29] (take 3 days)))
      (is (= 5 (count (take-while #(<= % 60) days)))))
    ;; #endregion
    ))
