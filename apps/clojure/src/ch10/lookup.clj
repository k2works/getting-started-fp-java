(ns ch10.lookup
  (:require [clojure.string :as str]))

;; #region validate
(defn- checksum [isbn]
  (reduce + (map * (cycle [1 3]) (map #(Character/digit ^char % 10) isbn))))

(defn validate [input]
  (let [isbn (str/replace input "-" "")]
    (if (and (re-matches #"[0-9]{13}" isbn)
             (zero? (mod (checksum isbn) 10)))
      {:ok isbn}
      {:error :invalid-isbn :input input})))
;; #endregion

;; #region title-of
(defn bind [result f]
  (if (:error result)
    result
    (f (:ok result))))

(defn title-of [find-title input]
  (-> (validate input)
      (bind find-title)))
;; #endregion

;; #region all-titles
(defn all-titles [find-title inputs]
  (reduce (fn [titles input]
            (let [result (title-of find-title input)]
              (if (:error result)
                (reduced result)
                (update titles :ok conj (:ok result)))))
          {:ok []}
          inputs))
;; #endregion
