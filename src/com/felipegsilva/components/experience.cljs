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
                            "md:group-hover/list:opacity-75 md:hover:!opacity-100")}
               ;; Main scannable row
               (d/div {:class "flex flex-col sm:flex-row sm:items-baseline sm:justify-between gap-1"}
                      (d/div {:class "flex flex-wrap items-baseline gap-x-2"}
                             (if url
                               (d/a {:href url
                                     :target "_blank"
                                     :rel "noopener noreferrer"
                                     :class (str "font-bold text-[17px] sm:text-[18px] underline decoration-1 underline-offset-4 transition-colors "
                                                 (if is-dark?
                                                   "text-[#FFFFFF] decoration-[#8A867A] hover:decoration-[#EB7B62] hover:text-[#EB7B62]"
                                                   "text-[#090908] decoration-[#8A8577] hover:decoration-[#A8321D] hover:text-[#A8321D]"))}
                                    company)
                               (d/span {:class (str "font-bold text-[17px] sm:text-[18px] "
                                                    (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                                       company))
                             (d/span {:class (str "text-[15.5px] sm:text-base font-medium "
                                                  (if is-dark? "text-[#E6E2D8]" "text-[#22211D]"))}
                                     (str "— " title)))

                      (d/div {:class "flex items-center gap-3 flex-shrink-0"}
                             (d/span {:class (str "font-mono font-medium text-[13px] tabular-nums "
                                                  (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                     period)
                             (when expandable?
                               (d/button {:type "button"
                                          :on-click on-toggle
                                          :aria-expanded expanded?
                                          :aria-label (str "Toggle details for " company)
                                          :class (str "font-mono font-bold text-base leading-none w-6 h-6 inline-flex items-center justify-center transition-colors "
                                                      (if is-dark?
                                                        "text-[#E0DCD2] hover:text-[#EB7B62]"
                                                        "text-[#242320] hover:text-[#A8321D]"))}
                                         (if expanded? "−" "+")))))

               ;; Concise 1-line summary (clickable if expandable)
               (when summary
                 (d/p {:on-click (when expandable? on-toggle)
                       :class (str "mt-2.5 text-[15.5px] sm:text-base font-medium leading-[1.72] max-w-[62ch] "
                                   (when expandable? "cursor-pointer ")
                                   (if is-dark? "text-[#EFECE4]" "text-[#1A1917]"))}
                      summary))

               ;; Progressive disclosure: smooth accordion with full bullets + stack line
               (when expandable?
                 (d/div {:class "accordion-grid"
                         :data-open (if expanded? "true" "false")}
                        (d/div {:class "accordion-inner"}
                               (d/div {:class (str "mt-4 pl-4 border-l-2 space-y-3 "
                                                   (if is-dark? "border-[#56544A]" "border-[#ABA697]"))}
                                      (d/ul {:class "space-y-2.5"}
                                            (map-indexed
                                             (fn [idx bullet]
                                               (d/li {:key idx
                                                      :class (str "text-[15px] sm:text-[15.5px] font-medium leading-[1.72] "
                                                                  (if is-dark? "text-[#F5F2EB]" "text-[#141311]"))}
                                                     bullet))
                                             bullets))
                                      (when stack
                                        (d/p {:class (str "font-mono font-medium text-[12.5px] pt-1 "
                                                          (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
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
                            (if is-dark? "border-[#3A3932]" "border-[#C7C2B5]"))}
               ;; Left 1/3 Label Column (grouped cleanly at top!)
               (d/div {:class "md:col-span-4 flex md:flex-col items-baseline md:items-start justify-between md:justify-start gap-2 md:gap-4"}
                      (d/div {}
                             (d/h2 {:class (str "text-sm font-bold tracking-wide "
                                                (if is-dark? "text-[#E6E2D8]" "text-[#1F1E1B]"))}
                                   (:label copy))
                             (d/p {:class (str "font-mono font-medium text-[13px] tabular-nums mt-1.5 "
                                               (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                  (:span copy)))
                      (d/button {:type "button"
                                 :on-click toggle-all
                                 :class (str "font-mono font-semibold text-[13px] underline decoration-1 underline-offset-4 transition-colors "
                                             (if is-dark?
                                               "text-[#E6E2D8] decoration-[#8A867A] hover:text-[#EB7B62] hover:decoration-[#EB7B62]"
                                               "text-[#1F1E1B] decoration-[#8A8577] hover:text-[#A8321D] hover:decoration-[#A8321D]"))}
                                (if all-expanded? (:collapse-all copy) (:expand-all copy))))

               ;; Right 2/3 Editorial List (item-by-item staggered scroll reveal)
               (d/div {:class (str "md:col-span-8 group/list divide-y "
                                   (if is-dark? "divide-[#302F29]" "divide-[#D2CEC1]"))}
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
