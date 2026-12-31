(ns ch03.bookshelf)

;; #region valid
(defn valid-isbn? [isbn]
  (let [digits (->> isbn
                    (filter #(Character/isDigit ^char %))
                    (map #(Character/digit ^char % 10)))
        checksum (reduce + (map * digits (cycle [1 3])))]
    (and (= 13 (count digits))
         (zero? (mod checksum 10)))))
;; #endregion

;; #region author-newest
(defn sort-by-author-then-newest [books]
  (sort-by (juxt :author (comp - :year)) books))
;; #endregion

;; #region by-category
(defn titles-by-category [books]
  (update-vals (group-by :category books)
               #(map :title %)))
;; #endregion
