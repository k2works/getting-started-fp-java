(ns ch06.resources
  (:require [clojure.java.io :as io]))

;; #region write-sales
(defn write-sales [file sales]
  (with-open [writer (io/writer file)]
    (doseq [{:keys [title amount]} sales]
      (.write writer (str title "," amount "\n")))))
;; #endregion

;; #region around
(defn opened [log action]
  (swap! log conj "開店")
  (try
    (action)
    (finally (swap! log conj "閉店"))))
;; #endregion

;; #region reserve
(defn reserve! [stock quantity]
  (dosync
   (let [enough? (>= @stock quantity)]
     (when enough? (alter stock - quantity))
     enough?)))
;; #endregion
