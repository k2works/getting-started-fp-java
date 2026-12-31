(ns ch02.catalog
  (:require [clojure.string :as str]))

;; #region containing
(defn containing [keyword]
  (fn [title] (str/includes? title keyword)))
;; #endregion

;; #region describe-first
(defn describe-first [prefix titles]
  (if-let [title (first (filter #(str/starts-with? % prefix) titles))]
    (str "見つかりました: " title)
    "該当なし"))
;; #endregion

;; #region join-labels
(defn join-labels [titles]
  (str/join "、" (map #(str "『" % "』") titles)))
;; #endregion
