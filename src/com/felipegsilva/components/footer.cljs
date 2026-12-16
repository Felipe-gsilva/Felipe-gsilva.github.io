(ns com.felipegsilva.components.footer
  (:require
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc]]
   [helix.dom :as d]))

(defnc footer [{:keys [lang is-dark?]}]
  (let [copy (:footer (i18n/get-copy lang))]
    (d/footer {:class (str "py-10 border-t flex flex-col sm:flex-row sm:items-center sm:justify-between gap-3 font-mono text-[11px] "
                           (if is-dark?
                             "border-[#282824] text-[#8E8B82]"
                             "border-[#DDDAD0] text-[#5F5D56]"))}
              (d/span {} (:left copy))
              (d/div {:class "flex items-center gap-4"}
                     (d/span {} (:right copy))
                     (d/a {:href "#top"
                           :class (str "underline decoration-1 underline-offset-4 transition-colors "
                                       (if is-dark?
                                         "decoration-[#3A3934] hover:text-[#EFECE5] hover:decoration-[#EFECE5]"
                                         "decoration-[#C8C4B8] hover:text-[#141412] hover:decoration-[#141412]"))}
                          (str (:top copy) " ↑"))))))
