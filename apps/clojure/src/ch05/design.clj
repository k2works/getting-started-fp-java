(ns ch05.design
  (:require [clojure.string :as str]))

;; #region estimate
(defn estimate [find-price title quantity]
  (* (find-price title) quantity))
;; #endregion

;; #region rules
(defn member-discount [price]
  (quot (* price 90) 100))

(defn coupon [amount]
  (fn [price] (max 0 (- price amount))))

(defn apply-rules [price & rules]
  ((apply comp (reverse rules)) price))
;; #endregion

;; #region search
(defn titled [keyword]
  (fn [item] (str/includes? (:title item) keyword)))

(defn up-to [price]
  (fn [item] (<= (:price item) price)))

(defn search [items & conditions]
  (filter (fn [item] (every? #(% item) conditions)) items))
;; #endregion
