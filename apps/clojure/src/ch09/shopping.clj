(ns ch09.shopping)

;; #region cheapest
(defn pick [quotes]
  (when-let [available (seq (filter :in-stock quotes))]
    (apply min-key :total available)))

(defn cheapest [inquire stores]
  (pick (map inquire stores)))
;; #endregion

;; #region concurrent
(defn cheapest-concurrently [inquire stores]
  (let [inquiries (mapv #(future (inquire %)) stores)]
    (pick (map deref inquiries))))
;; #endregion
