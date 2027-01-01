(ns ch12.idioms)

;; #region featured
(defn featured [books]
  (->> books
       (filter #(pos? (:stock %)))
       (filter #(>= (:rating %) 4.0))
       (sort-by :price >)
       (take 2)
       (map :title)))
;; #endregion

;; #region capture
(defn discount-later [price]
  (let [rate 90
        discounted #(quot (* price rate) 100)
        rate 50]
    {:rate rate :discounted (discounted)}))
;; #endregion

;; #region atom
(defn discount-with-atom [price]
  (let [rate (atom 90)
        discounted #(quot (* price @rate) 100)]
    (reset! rate 50)
    (discounted)))
;; #endregion
