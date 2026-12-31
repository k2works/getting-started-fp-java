(ns ch04.inventory)

;; #region count
(defn count-by-tag [books]
  (frequencies (mapcat :tags books)))
;; #endregion

;; #region expensive
(defn expensive-titles-by-publisher [books]
  (update-vals (group-by :publisher books)
               (fn [group]
                 (->> group
                      (filter #(>= (:price %) 3000))
                      (map :title)))))
;; #endregion

;; #region price-range
(defn price-range [books]
  (when (seq books)
    (zipmap [:lowest :highest]
            (apply (juxt min max) (map :price books)))))
;; #endregion
