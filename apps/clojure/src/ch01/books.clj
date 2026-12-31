(ns ch01.books)

;; #region out-of-stock
(defn out-of-stock? [books]
  (boolean (some #(zero? (:stock %)) books)))
;; #endregion

;; #region highly-rated
(defn total-reviews-of-highly-rated [books]
  (->> books
       (filter #(>= (:rating %) 4.0))
       (map :review-count)
       (reduce +)))
;; #endregion

;; #region total-reviews
(defn total-reviews [condition books]
  (->> books
       (filter condition)
       (map :review-count)
       (reduce +)))
;; #endregion
