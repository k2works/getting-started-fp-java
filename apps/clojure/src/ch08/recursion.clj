(ns ch08.recursion)

;; #region balance
(defn balance [amounts]
  (loop [[amount & others :as remaining] amounts
         total 0]
    (if (empty? remaining)
      total
      (recur others (+ total amount)))))
;; #endregion

;; #region fewest
(def cards [400 300 100])

(def fewest
  (memoize
   (fn [amount]
     (if (zero? amount)
       0
       (inc (apply min (map #(fewest (- amount %))
                            (filter #(<= % amount) cards))))))))
;; #endregion
