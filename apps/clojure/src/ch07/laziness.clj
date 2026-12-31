(ns ch07.laziness)

;; #region page
(defn book-page [title load]
  {:title title
   :recommendations (delay (load))})
;; #endregion

;; #region ship
(defn can-ship? [in-stock? deliverable?]
  (and (in-stock?) (deliverable?)))
;; #endregion

;; #region deliveries
(defn deliveries [first-day interval]
  (iterate #(+ % interval) first-day))
;; #endregion
