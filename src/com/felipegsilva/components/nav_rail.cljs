(ns com.felipegsilva.components.nav-rail
  (:require
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc $ <>]]
   [helix.dom :as d]
   [refx.alpha :as refx]))

(defnc lang-switch [{:keys [lang is-dark?]}]
  (d/div {:class "inline-flex items-center gap-1.5 font-mono text-[11px]"
          :role "group"
          :aria-label "Language switcher"}
         (d/button {:type "button"
                    :on-click #(refx/dispatch-sync [:app/set-lang "en"])
                    :aria-pressed (= lang "en")
                    :class (str "transition-colors duration-150 "
                                (if (= lang "en")
                                  (if is-dark?
                                    "text-[#EFECE5] underline decoration-[#D96B52] underline-offset-4"
                                    "text-[#141412] underline decoration-[#B8432E] underline-offset-4")
                                  (if is-dark?
                                    "text-[#8E8B82] hover:text-[#EFECE5]"
                                    "text-[#6B6961] hover:text-[#141412]")))}
                   "EN")
         (d/span {:class "opacity-45 select-none"} "/")
         (d/button {:type "button"
                    :on-click #(refx/dispatch-sync [:app/set-lang "pt"])
                    :aria-pressed (= lang "pt")
                    :class (str "transition-colors duration-150 "
                                (if (= lang "pt")
                                  (if is-dark?
                                    "text-[#EFECE5] underline decoration-[#D96B52] underline-offset-4"
                                    "text-[#141412] underline decoration-[#B8432E] underline-offset-4")
                                  (if is-dark?
                                    "text-[#8E8B82] hover:text-[#EFECE5]"
                                    "text-[#6B6961] hover:text-[#141412]")))}
                   "PT")))

(defnc theme-switch [{:keys [lang is-dark?]}]
  (let [topbar (:topbar (i18n/get-copy lang))]
    (d/button {:type "button"
               :on-click #(refx/dispatch-sync [:app/set-theme (if is-dark? "light" "dark")])
               :class (str "font-mono text-[11px] text-left transition-colors duration-150 "
                           (if is-dark?
                             "text-[#9A978E] hover:text-[#EFECE5]"
                             "text-[#5F5D56] hover:text-[#141412]"))}
              (if is-dark? (:theme-light topbar) (:theme-dark topbar)))))

(defnc nav-rail [{:keys [lang is-dark? active-section]}]
  (let [copy (i18n/get-copy lang)
        nav-items (:nav copy)]
    (<>
     ;; Desktop Vertical Left Rail (xl+, sits cleanly in left margin)
     (d/aside {:class "hidden xl:flex fixed left-8 2xl:left-14 top-[42%] -translate-y-1/2 z-30 flex-col gap-6 w-32"
               :aria-label "Section navigation"}
              ;; Vertical section list with subtle left rule + active vermilion indicator
              (d/nav {:class (str "flex flex-col border-l pl-3.5 space-y-2.5 "
                                  (if is-dark? "border-[#282824]" "border-[#DDDAD0]"))}
                     (for [{:keys [id label]} nav-items]
                       (let [active? (= active-section id)]
                         (d/a {:key id
                               :href (str "#" id)
                               :class (str "relative text-xs transition-colors duration-150 "
                                           (if active?
                                             (if is-dark?
                                               "text-[#EFECE5] font-medium"
                                               "text-[#141412] font-medium")
                                             (if is-dark?
                                               "text-[#8E8B82] hover:text-[#EFECE5]"
                                               "text-[#5F5D56] hover:text-[#141412]")))}
                              ;; Active hairline mark directly on the vertical rail
                              (when active?
                                (d/span {:class (str "absolute -left-[15px] top-1/2 -translate-y-1/2 w-[1.5px] h-3.5 "
                                                     (if is-dark? "bg-[#D96B52]" "bg-[#B8432E]"))}))
                              label))))

              ;; Controls stacked subtly below the list
              (d/div {:class (str "pl-3.5 pt-4 border-t flex flex-col items-start gap-2.5 "
                                  (if is-dark? "border-[#282824]" "border-[#DDDAD0]"))}
                     ($ lang-switch {:lang lang :is-dark? is-dark?})
                     ($ theme-switch {:lang lang :is-dark? is-dark?})))

     ;; Mobile & Tablet Sticky Top Bar (< xl)
     (d/div {:class (str "xl:hidden sticky top-0 z-40 backdrop-blur-md border-b "
                         (if is-dark?
                           "bg-[#0E0E0D]/85 border-[#282824]"
                           "bg-[#FAF9F5]/85 border-[#DDDAD0]"))}
            (d/div {:class "max-w-[920px] mx-auto px-6 sm:px-10"}
                   ;; Top row on mobile: compact brand + controls; on sm+: inline with nav
                   (d/div {:class "flex items-center justify-between gap-4 py-3 sm:py-3.5"}
                          (d/a {:href "#top"
                                :class (str "sm:hidden font-serif text-base "
                                            (if is-dark? "text-[#EFECE5]" "text-[#141412]"))}
                               "F. G. Silva")

                          ;; Inline nav on tablet (sm .. xl)
                          (d/nav {:class "hidden sm:flex items-center gap-6 text-xs"
                                  :aria-label "Primary navigation"}
                                 (for [{:keys [id label]} nav-items]
                                   (let [active? (= active-section id)]
                                     (d/a {:key id
                                           :href (str "#" id)
                                           :class (str "transition-colors duration-150 "
                                                       (if active?
                                                         (if is-dark?
                                                           "text-[#EFECE5] font-medium underline decoration-[#D96B52] underline-offset-4"
                                                           "text-[#141412] font-medium underline decoration-[#B8432E] underline-offset-4")
                                                         (if is-dark?
                                                           "text-[#8E8B82] hover:text-[#EFECE5]"
                                                           "text-[#5F5D56] hover:text-[#141412]")))}
                                          label))))

                          ;; Language + Theme Controls
                          (d/div {:class "flex items-center gap-3.5"}
                                 ($ lang-switch {:lang lang :is-dark? is-dark?})
                                 (d/span {:class (str "text-xs opacity-35 select-none "
                                                      (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                                         "·")
                                 ($ theme-switch {:lang lang :is-dark? is-dark?})))

                   ;; Compact scrollable section bar on small mobile (< sm)
                   (d/nav {:class (str "sm:hidden flex items-center gap-5 overflow-x-auto pb-2.5 pt-1 text-xs border-t "
                                       (if is-dark? "border-[#22221E]" "border-[#E6E3DA]"))
                           :aria-label "Mobile section navigation"}
                          (for [{:keys [id label]} nav-items]
                            (let [active? (= active-section id)]
                              (d/a {:key id
                                    :href (str "#" id)
                                    :class (str "whitespace-nowrap transition-colors duration-150 "
                                                (if active?
                                                  (if is-dark?
                                                    "text-[#EFECE5] font-medium underline decoration-[#D96B52] underline-offset-4"
                                                    "text-[#141412] font-medium underline decoration-[#B8432E] underline-offset-4")
                                                  (if is-dark?
                                                    "text-[#8E8B82] hover:text-[#EFECE5]"
                                                    "text-[#5F5D56] hover:text-[#141412]")))}
                                   label)))))))))
