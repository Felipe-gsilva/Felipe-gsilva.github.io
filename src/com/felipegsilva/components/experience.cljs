(ns com.felipegsilva.components.experience
  (:require
   [com.felipegsilva.components.reveal :refer [reveal]]
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc $]]
   [helix.dom :as d]
   [helix.hooks :as hooks]))

(defnc exp-row [{:keys [item expanded? on-toggle is-dark?]}]
  (let [{:keys [title company url period summary bullets stack]} item
        expandable? (boolean (seq bullets))]
    (d/article {:class (str "transition-opacity duration-200 "
                            "md:group-hover/list:opacity-45 md:hover:!opacity-100")}
               ;; Main scannable row
               (d/div {:class "flex flex-col sm:flex-row sm:items-baseline sm:justify-between gap-1"}
                      (d/div {:class "flex flex-wrap items-baseline gap-x-2"}
                             (if url
                               (d/a {:href url
                                     :target "_blank"
                                     :rel "noopener noreferrer"
                                     :class (str "font-medium text-[15px] underline decoration-1 underline-offset-4 transition-colors "
                                                 (if is-dark?
                                                   "text-[#EFECE5] decoration-[#3D3C37] hover:decoration-[#D96B52] hover:text-[#D96B52]"
                                                   "text-[#141412] decoration-[#C8C4B8] hover:decoration-[#B8432E] hover:text-[#B8432E]"))}
                                    company)
                               (d/span {:class (str "font-medium text-[15px] "
                                                    (if is-dark? "text-[#EFECE5]" "text-[#141412]"))}
                                       company))
                             (d/span {:class (str "text-sm "
                                                  (if is-dark? "text-[#A8A59B]" "text-[#5F5D56]"))}
                                     (str "— " title)))

                      (d/div {:class "flex items-center gap-3 flex-shrink-0"}
                             (d/span {:class (str "font-mono text-xs tabular-nums "
                                                  (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                                     period)
                             (when expandable?
                               (d/button {:type "button"
                                          :on-click on-toggle
                                          :aria-expanded expanded?
                                          :aria-label (str "Toggle details for " company)
                                          :class (str "font-mono text-sm leading-none w-5 h-5 inline-flex items-center justify-center transition-colors "
                                                      (if is-dark?
                                                        "text-[#9A978E] hover:text-[#D96B52]"
                                                        "text-[#5F5D56] hover:text-[#B8432E]"))}
                                         (if expanded? "−" "+")))))

               ;; Concise 1-line summary (clickable if expandable)
               (when summary
                 (d/p {:on-click (when expandable? on-toggle)
                       :class (str "mt-2 text-sm leading-[1.68] max-w-[60ch] "
                                   (when expandable? "cursor-pointer ")
                                   (if is-dark? "text-[#B2AFA5]" "text-[#4A4943]"))}
                      summary))

               ;; Progressive disclosure: smooth accordion with full bullets + stack line
               (when expandable?
                 (d/div {:class "accordion-grid"
                         :data-open (if expanded? "true" "false")}
                        (d/div {:class "accordion-inner"}
                               (d/div {:class (str "mt-4 pl-4 border-l space-y-3 "
                                                   (if is-dark? "border-[#32322D]" "border-[#CFCBC0]"))}
                                      (d/ul {:class "space-y-2"}
                                            (map-indexed
                                             (fn [idx bullet]
                                               (d/li {:key idx
                                                      :class (str "text-[13.5px] leading-[1.68] "
                                                                  (if is-dark? "text-[#C2BFB5]" "text-[#34332F]"))}
                                                     bullet))
                                             bullets))
                                      (when stack
                                        (d/p {:class (str "font-mono text-[11px] pt-1 "
                                                          (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                                             stack)))))))))

(defnc experience [{:keys [lang is-dark?]}]
  (let [copy (:experience (i18n/get-copy lang))
        items (:items copy)
        expandable-ids (set (keep #(when (seq (:bullets %)) (:id %)) items))
        [expanded-set set-expanded-set!] (hooks/use-state #{})
        all-expanded? (and (seq expandable-ids)
                           (= (count expanded-set) (count expandable-ids)))
        toggle-one (fn [id]
                     (set-expanded-set!
                      (fn [curr]
                        (if (contains? curr id)
                          (disj curr id)
                          (conj curr id)))))
        toggle-all (fn []
                     (set-expanded-set!
                      (if all-expanded? #{} expandable-ids)))]
    (d/section {:id "experience"
                :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t "
                            (if is-dark? "border-[#282824]" "border-[#DDDAD0]"))}
               ;; Left 1/3 Label Column (grouped cleanly at top!)
               (d/div {:class "md:col-span-4 flex md:flex-col items-baseline md:items-start justify-between md:justify-start gap-2 md:gap-4"}
                      (d/div {}
                             (d/h2 {:class (str "text-xs font-medium tracking-wide "
                                                (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                                   (:label copy))
                             (d/p {:class (str "font-mono text-[11px] tabular-nums mt-1 "
                                               (if is-dark? "text-[#8E8B82]" "text-[#6B6961]"))}
                                  (:span copy)))
                      (d/button {:type "button"
                                 :on-click toggle-all
                                 :class (str "font-mono text-[11px] underline decoration-1 underline-offset-4 transition-colors "
                                             (if is-dark?
                                               "text-[#9A978E] decoration-[#3A3934] hover:text-[#D96B52] hover:decoration-[#D96B52]"
                                               "text-[#5F5D56] decoration-[#C8C4B8] hover:text-[#B8432E] hover:decoration-[#B8432E]"))}
                                (if all-expanded? (:collapse-all copy) (:expand-all copy))))

               ;; Right 2/3 Editorial List (item-by-item staggered scroll reveal)
               (d/div {:class (str "md:col-span-8 group/list divide-y "
                                   (if is-dark? "divide-[#22221E]" "divide-[#E4E1D8]"))}
                      (map-indexed
                       (fn [idx item]
                         ($ reveal {:key (:id item)
                                    :delay-ms (* idx 65)
                                    :class "py-6 first:pt-0 last:pb-0"}
                            ($ exp-row {:item item
                                        :expanded? (contains? expanded-set (:id item))
                                        :on-toggle #(toggle-one (:id item))
                                        :is-dark? is-dark?})))
                       items)))))
