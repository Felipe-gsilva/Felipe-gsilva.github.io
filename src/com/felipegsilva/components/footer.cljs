(ns com.felipegsilva.components.footer
  (:require
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc]]
   [helix.dom :as d]))

(defnc footer [{:keys [lang is-dark?]}]
  (let [copy (:footer (i18n/get-copy lang))]
    (d/footer {:class (str "py-10 border-t flex flex-col sm:flex-row sm:items-center sm:justify-between gap-3 font-mono font-medium text-[13px] "
                           (if is-dark?
                             "border-[#3A3932] text-[#D0CCC1]"
                             "border-[#C7C2B5] text-[#383731]"))}
              (d/span {} (:left copy))
              (d/div {:class "flex items-center gap-4"}
                     (d/span {} (:right copy))
                     (d/a {:href "#top"
                           :class (str "font-semibold underline decoration-1 underline-offset-4 transition-colors "
                                       (if is-dark?
                                         "decoration-[#8A867A] hover:text-[#FFFFFF] hover:decoration-[#FFFFFF]"
                                         "decoration-[#8A8577] hover:text-[#090908] hover:decoration-[#090908]"))}
                          (str (:top copy) " ↑"))))))
