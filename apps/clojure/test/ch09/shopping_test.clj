(ns ch09.shopping-test
  (:require [ch09.shopping :refer [cheapest cheapest-concurrently]]
            [clojure.test :refer [deftest is testing]])
  (:import [java.util.concurrent CyclicBarrier TimeUnit]))

;; #region quotes
(def quotes
  {"駅前店" {:store "駅前店" :total 2800 :in-stock true}
   "港町店" {:store "港町店" :total 2650 :in-stock true}
   "丘の上店" {:store "丘の上店" :total 2300 :in-stock false}})
;; #endregion

(deftest cheapest-test
  (testing "在庫のある店から、最も安い店を選ぶ"
    ;; #region cheapest-use
    (is (= "港町店" (:store (cheapest quotes (keys quotes)))))
    ;; #endregion
    (is (nil? (cheapest quotes ["丘の上店"])))))

(deftest cheapest-concurrently-test
  (testing "すべての店への照会を、同時に進める"
    ;; #region concurrent-use
    (let [all-started (CyclicBarrier. (count quotes))
          inquire (fn [store]
                    (.await all-started 10 TimeUnit/SECONDS)
                    (quotes store))]
      (is (= "港町店" (:store (cheapest-concurrently inquire (keys quotes))))))
    ;; #endregion
    ))
