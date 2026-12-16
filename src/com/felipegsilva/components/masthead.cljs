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
        link-class (str "underline decoration-1 underline-offset-4 transition-colors duration-150 "
                        (if is-dark?
                          "decoration-[#3D3C37] text-[#EFECE5] hover:decoration-[#D96B52] hover:text-[#D96B52]"
                          "decoration-[#C8C4B8] text-[#141412] hover:decoration-[#B8432E] hover:text-[#B8432E]"))]
    (d/header {:id "top"}
              ;; Choreographed Editorial Masthead
              (d/div {:class "pt-12 sm:pt-16 xl:pt-24 pb-12 sm:pb-16 space-y-6"}
                     (d/div {:class "space-y-3"}
                            (d/h1 {:class (str "enter-1 font-serif font-medium text-4xl sm:text-[3.35rem] leading-[1.04] tracking-[-0.03em] "
                                               (if is-dark? "text-[#EFECE5]" "text-[#141412]"))}
                                  "Felipe Gomes da Silva")
                            (d/p {:class (str "enter-2 text-[15px] sm:text-base "
                                              (if is-dark? "text-[#A8A59B]" "text-[#4A4943]"))}
                                 (:role mh)))

                     ;; Direct Contact Line
                     (d/div {:class (str "enter-3 flex flex-wrap items-center gap-x-5 gap-y-2 text-sm "
                                         (if is-dark? "text-[#A8A59B]" "text-[#4A4943]"))}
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
                                               :class (str "font-mono text-[11px] transition-colors duration-150 "
                                                           (if copied?
                                                             (if is-dark? "text-[#D96B52]" "text-[#B8432E]")
                                                             (if is-dark?
                                                               "text-[#8E8B82] hover:text-[#EFECE5]"
                                                               "text-[#5F5D56] hover:text-[#141412]")))}
                                              (str "[" (if copied? (:copied-hint mh) (:copy-hint mh)) "]")))))

              ;; Swiss 1/3 + 2/3 Profile Row
              (d/div {:class (str "enter-4 grid grid-cols-1 md:grid-cols-12 gap-y-4 md:gap-x-8 py-12 border-t "
                                  (if is-dark? "border-[#282824]" "border-[#DDDAD0]"))}
                     (d/div {:class "md:col-span-4"}
                            (d/h2 {:class (str "text-xs font-medium tracking-wide "
                                               (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                                  (:label profile))
                            (d/p {:class (str "font-mono text-[11px] mt-1 "
                                              (if is-dark? "text-[#8E8B82]" "text-[#6B6961]"))}
                                 (:location topbar)))
                     (d/div {:class (str "md:col-span-8 space-y-4 text-[15px] leading-[1.72] max-w-[60ch] "
                                         (if is-dark? "text-[#CBC8BE]" "text-[#2D2C28]"))}
                            (d/p {} (:bio-1 profile))
                            (d/p {} (:bio-2 profile)))))))
