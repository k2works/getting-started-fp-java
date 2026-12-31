(ns ch11.refactoring)

;; #region weeks
(defn weeks-until [budget price]
  (->> (iterate #(quot (* % 90) 100) price)
       (take-while #(> % budget))
       count))
;; #endregion

;; #region totals
(defn totals-by-store [sales]
  (reduce (fn [totals {:keys [store amount]}]
            (update totals store (fnil + 0) amount))
          {}
          sales))
;; #endregion

;; #region pairs
(defn pairs [items amount]
  (for [[first-item & others] (take-while seq (iterate rest items))
        second-item others
        :when (= amount (+ (:price first-item) (:price second-item)))]
    [(:title first-item) (:title second-item)]))
;; #endregion
