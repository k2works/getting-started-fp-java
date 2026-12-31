(ns ch13.report
  (:require [clojure.string :as str]))

;; #region parse
(defn parse [line]
  (let [[store _ quantity price :as columns] (str/split line #",")]
    (if (not= 4 (count columns))
      {:error (str "列の数が違います: " line)}
      (let [quantity (parse-long quantity)
            price (parse-long price)]
        (if (and quantity price)
          {:store store :amount (* quantity price)}
          {:error (str "数値ではありません: " line)})))))
;; #endregion

;; #region summarize
(defn summarize [lines]
  (let [{failures true sales false} (group-by #(contains? % :error) (map parse lines))
        totals (reduce (fn [totals {:keys [store amount]}]
                         (update totals store (fnil + 0) amount))
                       {}
                       sales)]
    {:totals (sort-by (juxt (comp - val) key) totals)
     :failures (map :error failures)}))
;; #endregion

;; #region render
(defn render [{:keys [totals failures]}]
  (concat ["売上レポート"]
          (for [[store amount] totals]
            (str store ": " amount " 円"))
          [(str "合計: " (reduce + (map val totals)) " 円")
           (str "読めなかった行: " (count failures))]))
;; #endregion
