(ns com.felipegsilva.components.nav-rail
  (:require
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc $ <>]]
   [helix.dom :as d]
   [refx.alpha :as refx]))

(defnc lang-switch [{:keys [lang is-dark?]}]
  (d/div {:class "inline-flex items-center gap-1.5 font-mono text-[13px] font-medium"
          :role "group"
          :aria-label "Language switcher"}
         (d/button {:type "button"
                    :on-click #(refx/dispatch-sync [:app/set-lang "en"])
                    :aria-pressed (= lang "en")
                    :class (str "transition-colors duration-150 "
                                (if (= lang "en")
                                  (if is-dark?
                                    "text-[#FFFFFF] font-bold underline decoration-[#EB7B62] decoration-2 underline-offset-4"
                                    "text-[#090908] font-bold underline decoration-[#A8321D] decoration-2 underline-offset-4")
                                  (if is-dark?
                                    "text-[#D0CCC1] hover:text-[#FFFFFF]"
                                    "text-[#383731] hover:text-[#090908]")))}
                   "EN")
         (d/span {:class (str "select-none " (if is-dark? "text-[#7A776D]" "text-[#8F8B7E]"))} "/")
         (d/button {:type "button"
                    :on-click #(refx/dispatch-sync [:app/set-lang "pt"])
                    :aria-pressed (= lang "pt")
                    :class (str "transition-colors duration-150 "
                                (if (= lang "pt")
                                  (if is-dark?
                                    "text-[#FFFFFF] font-bold underline decoration-[#EB7B62] decoration-2 underline-offset-4"
                                    "text-[#090908] font-bold underline decoration-[#A8321D] decoration-2 underline-offset-4")
                                  (if is-dark?
                                    "text-[#D0CCC1] hover:text-[#FFFFFF]"
                                    "text-[#383731] hover:text-[#090908]")))}
                   "PT")))

(defnc theme-switch [{:keys [lang is-dark?]}]
  (let [topbar (:topbar (i18n/get-copy lang))]
    (d/button {:type "button"
               :on-click #(refx/dispatch-sync [:app/set-theme (if is-dark? "light" "dark")])
               :class (str "font-mono text-[13px] font-medium text-left transition-colors duration-150 "
                           (if is-dark?
                             "text-[#E0DCD2] hover:text-[#FFFFFF]"
                             "text-[#242320] hover:text-[#090908]"))}
              (if is-dark? (:theme-light topbar) (:theme-dark topbar)))))

(defnc nav-rail [{:keys [lang is-dark? active-section scrolled?]}]
  (let [copy (i18n/get-copy lang)
        nav-items (:nav copy)]
    (<>
     ;; Desktop Vertical Left Rail (xl+, sits cleanly in left margin)
     (d/aside {:class "hidden xl:flex fixed left-8 2xl:left-14 top-[42%] -translate-y-1/2 z-30 flex-col gap-6 w-36"
               :aria-label "Section navigation"}
              ;; Vertical section list with subtle left rule + active vermilion indicator
              (d/nav {:class (str "flex flex-col border-l pl-3.5 space-y-2.5 "
                                  (if is-dark? "border-[#3A3932]" "border-[#C7C2B5]"))}
                     (for [{:keys [id label]} nav-items]
                       (let [active? (= active-section id)]
                         (d/a {:key id
                               :href (str "#" id)
                               :class (str "relative text-[14px] transition-colors duration-150 "
                                           (if active?
                                             (if is-dark?
                                               "text-[#FFFFFF] font-bold"
                                               "text-[#090908] font-bold")
                                             (if is-dark?
                                               "text-[#D0CCC1] font-medium hover:text-[#FFFFFF]"
                                               "text-[#383731] font-medium hover:text-[#090908]")))}
                              ;; Active hairline mark directly on the vertical rail
                              (when active?
                                (d/span {:class (str "absolute -left-[15px] top-1/2 -translate-y-1/2 w-[2px] h-4 "
                                                     (if is-dark? "bg-[#EB7B62]" "bg-[#A8321D]"))}))
                              label))))

              ;; Controls stacked subtly below the list
              (d/div {:class (str "pl-3.5 pt-4 border-t flex flex-col items-start gap-2.5 "
                                  (if is-dark? "border-[#3A3932]" "border-[#C7C2B5]"))}
                     ($ lang-switch {:lang lang :is-dark? is-dark?})
                     ($ theme-switch {:lang lang :is-dark? is-dark?})))

     ;; Mobile & Tablet Sticky Top Bar (< xl): seamless transparent over header, light frosted bar on scroll
     (d/div {:class (str "xl:hidden sticky top-0 z-40 transition-colors duration-200 border-b "
                         (if scrolled?
                           (if is-dark?
                             "bg-[#0E0E0D]/90 backdrop-blur-sm border-[#36352F]/75"
                             "bg-[#FAF9F5]/90 backdrop-blur-sm border-[#CCC8BC]/75")
                           "bg-transparent border-transparent"))}
            (d/div {:class "max-w-[960px] mx-auto px-6 sm:px-10"}
                   ;; Top row on mobile: compact brand + controls; on sm+: inline with nav
                   (d/div {:class "flex items-center justify-between gap-4 py-3.5 sm:py-4"}
                          (d/a {:href "#top"
                                :class (str "sm:hidden font-serif font-bold text-[17px] tracking-[-0.015em] "
                                            (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                               "F. G. Silva")

                          ;; Inline nav on tablet (sm .. xl)
                          (d/nav {:class "hidden sm:flex items-center gap-6 text-[14px]"
                                  :aria-label "Primary navigation"}
                                 (for [{:keys [id label]} nav-items]
                                   (let [active? (= active-section id)]
                                     (d/a {:key id
                                           :href (str "#" id)
                                           :class (str "transition-colors duration-150 "
                                                       (if active?
                                                         (if is-dark?
                                                           "text-[#FFFFFF] font-bold underline decoration-[#EB7B62] decoration-2 underline-offset-4"
                                                           "text-[#090908] font-bold underline decoration-[#A8321D] decoration-2 underline-offset-4")
                                                         (if is-dark?
                                                           "text-[#D0CCC1] font-medium hover:text-[#FFFFFF]"
                                                           "text-[#383731] font-medium hover:text-[#090908]")))}
                                          label))))

                          ;; Language + Theme Controls
                          (d/div {:class "flex items-center gap-3.5"}
                                 ($ lang-switch {:lang lang :is-dark? is-dark?})
                                 (d/span {:class (str "text-xs select-none "
                                                      (if is-dark? "text-[#7A776D]" "text-[#8F8B7E]"))}
                                         "·")
                                 ($ theme-switch {:lang lang :is-dark? is-dark?})))

                   ;; Compact scrollable section bar on small mobile (< sm)
                   (d/nav {:class (str "sm:hidden flex items-center gap-5 overflow-x-auto pb-3 pt-1 text-[13.5px] transition-colors duration-300 "
                                       (if scrolled?
                                         (if is-dark? "border-t border-[#2C2B26]/70" "border-t border-[#D6D2C6]/70")
                                         ""))
                           :aria-label "Mobile section navigation"}
                          (for [{:keys [id label]} nav-items]
                            (let [active? (= active-section id)]
                              (d/a {:key id
                                    :href (str "#" id)
                                    :class (str "whitespace-nowrap transition-colors duration-150 "
                                                (if active?
                                                  (if is-dark?
                                                    "text-[#FFFFFF] font-bold underline decoration-[#EB7B62] decoration-2 underline-offset-4"
                                                    "text-[#090908] font-bold underline decoration-[#A8321D] decoration-2 underline-offset-4")
                                                  (if is-dark?
                                                    "text-[#D0CCC1] font-medium hover:text-[#FFFFFF]"
                                                    "text-[#383731] font-medium hover:text-[#090908]")))}
                                   label)))))))))
