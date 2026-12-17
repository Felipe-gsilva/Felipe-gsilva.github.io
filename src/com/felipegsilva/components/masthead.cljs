(ns com.felipegsilva.components.masthead
  (:require
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc]]
   [helix.dom :as d]
   [helix.hooks :as hooks]))

(defnc masthead [{:keys [lang is-dark?]}]
  (let [copy (i18n/get-copy lang)
        topbar (:topbar copy)
        mh (:masthead copy)
        profile (:profile copy)
        [copied? set-copied!] (hooks/use-state false)
        handle-copy (fn []
                      (when (and js/navigator (.-clipboard js/navigator))
                        (.writeText (.-clipboard js/navigator) (:email i18n/shared-links))
                        (set-copied! true)
                        (js/setTimeout #(set-copied! false) 1800)))
        link-class (str "font-semibold underline decoration-1 underline-offset-4 transition-colors duration-150 "
                        (if is-dark?
                          "decoration-[#8A867A] text-[#FFFFFF] hover:decoration-[#EB7B62] hover:text-[#EB7B62]"
                          "decoration-[#8A8577] text-[#090908] hover:decoration-[#A8321D] hover:text-[#A8321D]"))]
    (d/header {:id "top"}
              ;; Choreographed Editorial Masthead
              (d/div {:class "pt-10 sm:pt-14 xl:pt-24 pb-12 sm:pb-16 space-y-6"}
                     (d/div {:class "space-y-3"}
                            (d/h1 {:class (str "enter-1 font-serif font-bold text-[2.5rem] sm:text-[3.65rem] leading-[1.04] tracking-[-0.03em] "
                                               (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                                  "Felipe Gomes da Silva")
                            (d/p {:class (str "enter-2 font-medium text-[17px] sm:text-[19px] "
                                              (if is-dark? "text-[#EAE6DC]" "text-[#1C1B18]"))}
                                 (:role mh)))

                     ;; Direct Contact Line
                     (d/div {:class (str "enter-3 flex flex-wrap items-center gap-x-5 gap-y-2 text-[15.5px] sm:text-base "
                                         (if is-dark? "text-[#EAE6DC]" "text-[#1C1B18]"))}
                            (d/a {:href (:github i18n/shared-links)
                                  :target "_blank"
                                  :rel "noopener noreferrer"
                                  :class link-class}
                                 "GitHub")
                            (d/a {:href (:linkedin i18n/shared-links)
                                  :target "_blank"
                                  :rel "noopener noreferrer"
                                  :class link-class}
                                 "LinkedIn")
                            (d/a {:href (:lattes i18n/shared-links)
                                  :target "_blank"
                                  :rel "noopener noreferrer"
                                  :class link-class}
                                 "Lattes")
                            (d/span {:class "inline-flex items-baseline gap-2"}
                                    (d/a {:href (str "mailto:" (:email i18n/shared-links))
                                          :class link-class}
                                         (:email i18n/shared-links))
                                    (d/button {:type "button"
                                               :on-click handle-copy
                                               :class (str "font-mono font-medium text-[13px] transition-colors duration-150 "
                                                           (if copied?
                                                             (if is-dark? "text-[#EB7B62]" "text-[#A8321D]")
                                                             (if is-dark?
                                                               "text-[#D0CCC1] hover:text-[#FFFFFF]"
                                                               "text-[#383731] hover:text-[#090908]")))}
                                              (str "[" (if copied? (:copied-hint mh) (:copy-hint mh)) "]")))))

              ;; Swiss 1/3 + 2/3 Profile Row
              (d/div {:class (str "enter-4 grid grid-cols-1 md:grid-cols-12 gap-y-4 md:gap-x-8 py-12 border-t "
                                  (if is-dark? "border-[#3A3932]" "border-[#C7C2B5]"))}
                     (d/div {:class "md:col-span-4"}
                            (d/h2 {:class (str "text-sm font-bold tracking-wide "
                                               (if is-dark? "text-[#E6E2D8]" "text-[#1F1E1B]"))}
                                  (:label profile))
                            (d/p {:class (str "font-mono font-medium text-[13px] mt-1.5 "
                                              (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                 (:location topbar)))
                     (d/div {:class (str "md:col-span-8 space-y-4 text-[17px] sm:text-[18px] font-medium leading-[1.72] max-w-[62ch] "
                                         (if is-dark? "text-[#F5F2EB]" "text-[#141311]"))}
                            (d/p {} (:bio-1 profile))
                            (d/p {} (:bio-2 profile)))))))
