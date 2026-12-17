(ns com.felipegsilva.components.research
  (:require
   [com.felipegsilva.components.reveal :refer [reveal]]
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc $]]
   [helix.dom :as d]
   [helix.hooks :as hooks]))

(defnc publication-row [{:keys [pub labels is-dark?]}]
  (let [{:keys [venue status year title description paper-url code-url bibtex]} pub
        [show-bib? set-show-bib!] (hooks/use-state false)
        [copied? set-copied!] (hooks/use-state false)
        handle-copy-bib (fn []
                          (when (and js/navigator (.-clipboard js/navigator))
                            (.writeText (.-clipboard js/navigator) bibtex)
                            (set-copied! true)
                            (js/setTimeout #(set-copied! false) 1800)))
        action-class (str "font-semibold underline decoration-1 underline-offset-4 transition-colors "
                          (if is-dark?
                            "text-[#F5F2EB] decoration-[#8A867A] hover:text-[#EB7B62] hover:decoration-[#EB7B62]"
                            "text-[#141311] decoration-[#8A8577] hover:text-[#A8321D] hover:decoration-[#A8321D]"))]
    (d/article {:class "space-y-3"}
               ;; Venue + status + year line
               (d/div {:class "flex flex-wrap items-baseline justify-between gap-2 font-mono text-[13px] tabular-nums"}
                      (d/div {:class "flex items-center gap-2"}
                             (d/span {:class (str "inline-block w-2 h-2 rounded-full flex-shrink-0 "
                                                  (if is-dark? "bg-[#EB7B62]" "bg-[#A8321D]"))})
                             (d/span {:class (str "font-bold " (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                                     venue)
                             (d/span {:class (str "font-medium " (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                     (str "· " status)))
                      (d/span {:class (str "font-medium " (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                              year))

               ;; Paper title in Bricolage Grotesque (upright, no faux italic)
               (d/h3 {:class (str "font-serif font-bold text-[1.25rem] sm:text-[1.35rem] leading-[1.3] tracking-[-0.015em] "
                                  (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                     title)

               ;; Abstract / benchmark summary
               (d/p {:class (str "text-[15.5px] sm:text-base font-medium leading-[1.72] max-w-[62ch] "
                                 (if is-dark? "text-[#EFECE4]" "text-[#1A1917]"))}
                    description)

               ;; Pure typographic action links
               (d/div {:class "flex flex-wrap items-center gap-x-5 gap-y-1 pt-1 font-mono text-[13px]"}
                      (when paper-url
                        (d/a {:href paper-url
                              :target "_blank"
                              :rel "noopener noreferrer"
                              :class action-class}
                             (str (:paper-link labels) " ↗")))
                      (when code-url
                        (d/a {:href code-url
                              :target "_blank"
                              :rel "noopener noreferrer"
                              :class action-class}
                             (str (:code-link labels) " ↗")))
                      (d/button {:type "button"
                                 :on-click #(set-show-bib! (not show-bib?))
                                 :aria-expanded show-bib?
                                 :class (if show-bib?
                                          (str "font-bold underline decoration-1 underline-offset-4 "
                                               (if is-dark?
                                                 "text-[#EB7B62] decoration-[#EB7B62]"
                                                 "text-[#A8321D] decoration-[#A8321D]"))
                                          action-class)}
                                (:bibtex-link labels)))

               ;; Inline BibTeX (smooth grid accordion, left rule only)
               (d/div {:class "accordion-grid"
                       :data-open (if show-bib? "true" "false")}
                      (d/div {:class "accordion-inner"}
                             (d/div {:class (str "mt-3 pl-4 border-l-2 space-y-2 "
                                                 (if is-dark? "border-[#EB7B62]/85" "border-[#A8321D]/85"))}
                                    (d/div {:class "flex items-center justify-between font-mono text-[13px] font-semibold"}
                                           (d/span {:class (if is-dark? "text-[#D0CCC1]" "text-[#383731]")}
                                                   "BibTeX")
                                           (d/button {:type "button"
                                                      :on-click handle-copy-bib
                                                      :class (str "underline decoration-1 underline-offset-4 transition-colors "
                                                                  (if copied?
                                                                    (if is-dark?
                                                                      "text-[#EB7B62] decoration-[#EB7B62]"
                                                                      "text-[#A8321D] decoration-[#A8321D]")
                                                                    (if is-dark?
                                                                      "text-[#E6E2D8] decoration-[#8A867A] hover:text-[#FFFFFF]"
                                                                      "text-[#1F1E1B] decoration-[#8A8577] hover:text-[#090908]")))}
                                                     (if copied? (:copied-bibtex labels) (:copy-bibtex labels))))
                                    (d/pre {:class (str "text-[12.5px] font-mono font-medium leading-[1.65] overflow-x-auto "
                                                        (if is-dark? "text-[#EFECE4]" "text-[#1A1917]"))}
                                           (d/code {} bibtex))))))))

(defnc research [{:keys [lang is-dark?]}]
  (let [copy (:research (i18n/get-copy lang))
        pubs (:publications copy)
        init (:initiation copy)]
    (d/section {:id "research"
                :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t "
                            (if is-dark? "border-[#3A3932]" "border-[#C7C2B5]"))}
               ;; Left 1/3 Label Column
               (d/div {:class "md:col-span-4 space-y-4"}
                      (d/div {}
                             (d/h2 {:class (str "text-sm font-bold tracking-wide "
                                                (if is-dark? "text-[#E6E2D8]" "text-[#1F1E1B]"))}
                                   (:label copy))
                             (d/p {:class (str "font-mono font-medium text-[13px] mt-1.5 "
                                               (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                  (:sublabel copy)))
                      (d/div {}
                             (d/a {:href (:lattes i18n/shared-links)
                                   :target "_blank"
                                   :rel "noopener noreferrer"
                                   :class (str "font-mono font-semibold text-[13px] underline decoration-1 underline-offset-4 transition-colors "
                                               (if is-dark?
                                                 "text-[#E6E2D8] decoration-[#8A867A] hover:text-[#EB7B62] hover:decoration-[#EB7B62]"
                                                 "text-[#1F1E1B] decoration-[#8A8577] hover:text-[#A8321D] hover:decoration-[#A8321D]"))}
                                  (str (:lattes-link copy) " ↗"))))

               ;; Right 2/3 Publications + Scientific Initiation (staggered reveal)
               (d/div {:class (str "md:col-span-8 divide-y "
                                   (if is-dark? "divide-[#302F29]" "divide-[#D2CEC1]"))}
                      (map-indexed
                       (fn [idx pub]
                         ($ reveal {:key (:id pub)
                                    :delay-ms (* idx 75)
                                    :class "py-6 first:pt-0"}
                            ($ publication-row {:pub pub
                                                :labels copy
                                                :is-dark? is-dark?})))
                       pubs)

                      ;; Undergraduate Research / Scientific Initiation
                      ($ reveal {:key "lipai-ic"
                                 :delay-ms (* (count pubs) 75)
                                 :class "pt-6"}
                         (d/article {:class "space-y-2"}
                                    (d/div {:class "flex flex-col sm:flex-row sm:items-baseline sm:justify-between gap-1"}
                                           (d/span {:class (str "text-[16.5px] font-bold "
                                                                (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                                                   (:role init))
                                           (d/span {:class (str "font-mono font-medium text-[13px] tabular-nums "
                                                                (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                                   (:period init)))
                                    (d/p {:class (str "font-sans italic text-[15.5px] sm:text-base font-medium "
                                                      (if is-dark? "text-[#EFECE4]" "text-[#1A1917]"))}
                                         (:title init))))))))
