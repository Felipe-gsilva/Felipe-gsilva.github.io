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
        action-class (str "underline decoration-1 underline-offset-4 transition-colors "
                          (if is-dark?
                            "text-[#C2BFB5] decoration-[#3D3C37] hover:text-[#D96B52] hover:decoration-[#D96B52]"
                            "text-[#34332F] decoration-[#C8C4B8] hover:text-[#B8432E] hover:decoration-[#B8432E]"))]
    (d/article {:class "space-y-2.5"}
               ;; Venue + status + year line
               (d/div {:class "flex flex-wrap items-baseline justify-between gap-2 font-mono text-xs tabular-nums"}
                      (d/div {:class "flex items-center gap-2"}
                             (d/span {:class (str "inline-block w-1.5 h-1.5 rounded-full flex-shrink-0 "
                                                  (if is-dark? "bg-[#D96B52]" "bg-[#B8432E]"))})
                             (d/span {:class (if is-dark? "text-[#EFECE5]" "text-[#141412]")}
                                     venue)
                             (d/span {:class (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]")}
                                     (str "· " status)))
                      (d/span {:class (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]")}
                              year))

               ;; Paper title in Bricolage Grotesque (upright, no faux italic)
               (d/h3 {:class (str "font-serif font-medium text-lg sm:text-[1.18rem] leading-[1.32] tracking-[-0.015em] "
                                  (if is-dark? "text-[#EFECE5]" "text-[#141412]"))}
                     title)

               ;; Abstract / benchmark summary
               (d/p {:class (str "text-sm leading-[1.68] max-w-[60ch] "
                                 (if is-dark? "text-[#B2AFA5]" "text-[#4A4943]"))}
                    description)

               ;; Pure typographic action links
               (d/div {:class "flex flex-wrap items-center gap-x-5 gap-y-1 pt-1 font-mono text-xs"}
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
                                          (str "underline decoration-1 underline-offset-4 "
                                               (if is-dark?
                                                 "text-[#D96B52] decoration-[#D96B52]"
                                                 "text-[#B8432E] decoration-[#B8432E]"))
                                          action-class)}
                                (:bibtex-link labels)))

               ;; Inline BibTeX (smooth grid accordion, left rule only)
               (d/div {:class "accordion-grid"
                       :data-open (if show-bib? "true" "false")}
                      (d/div {:class "accordion-inner"}
                             (d/div {:class (str "mt-3 pl-4 border-l-2 space-y-2 "
                                                 (if is-dark? "border-[#D96B52]/75" "border-[#B8432E]/75"))}
                                    (d/div {:class "flex items-center justify-between font-mono text-[11px]"}
                                           (d/span {:class (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]")}
                                                   "BibTeX")
                                           (d/button {:type "button"
                                                      :on-click handle-copy-bib
                                                      :class (str "underline decoration-1 underline-offset-4 transition-colors "
                                                                  (if copied?
                                                                    (if is-dark?
                                                                      "text-[#D96B52] decoration-[#D96B52]"
                                                                      "text-[#B8432E] decoration-[#B8432E]")
                                                                    (if is-dark?
                                                                      "text-[#9A978E] decoration-[#3D3C37] hover:text-[#EFECE5]"
                                                                      "text-[#5F5D56] decoration-[#C8C4B8] hover:text-[#141412]")))}
                                                     (if copied? (:copied-bibtex labels) (:copy-bibtex labels))))
                                    (d/pre {:class (str "text-[11px] font-mono leading-[1.6] overflow-x-auto "
                                                        (if is-dark? "text-[#B2AFA5]" "text-[#4A4943]"))}
                                           (d/code {} bibtex))))))))

(defnc research [{:keys [lang is-dark?]}]
  (let [copy (:research (i18n/get-copy lang))
        pubs (:publications copy)
        init (:initiation copy)]
    (d/section {:id "research"
                :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t "
                            (if is-dark? "border-[#282824]" "border-[#DDDAD0]"))}
               ;; Left 1/3 Label Column
               (d/div {:class "md:col-span-4 space-y-4"}
                      (d/div {}
                             (d/h2 {:class (str "text-xs font-medium tracking-wide "
                                                (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                                   (:label copy))
                             (d/p {:class (str "font-mono text-[11px] mt-1 "
                                               (if is-dark? "text-[#8E8B82]" "text-[#6B6961]"))}
                                  (:sublabel copy)))
                      (d/div {}
                             (d/a {:href (:lattes i18n/shared-links)
                                   :target "_blank"
                                   :rel "noopener noreferrer"
                                   :class (str "font-mono text-[11px] underline decoration-1 underline-offset-4 transition-colors "
                                               (if is-dark?
                                                 "text-[#9A978E] decoration-[#3A3934] hover:text-[#D96B52] hover:decoration-[#D96B52]"
                                                 "text-[#5F5D56] decoration-[#C8C4B8] hover:text-[#B8432E] hover:decoration-[#B8432E]"))}
                                  (str (:lattes-link copy) " ↗"))))

               ;; Right 2/3 Publications + Scientific Initiation (staggered reveal)
               (d/div {:class (str "md:col-span-8 divide-y "
                                   (if is-dark? "divide-[#22221E]" "divide-[#E4E1D8]"))}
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
                         (d/article {:class "space-y-1.5"}
                                    (d/div {:class "flex flex-col sm:flex-row sm:items-baseline sm:justify-between gap-1"}
                                           (d/span {:class (str "text-sm font-medium "
                                                                (if is-dark? "text-[#EFECE5]" "text-[#141412]"))}
                                                   (:role init))
                                           (d/span {:class (str "font-mono text-xs tabular-nums "
                                                                (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                                                   (:period init)))
                                    (d/p {:class (str "font-sans italic text-[14.5px] "
                                                      (if is-dark? "text-[#B2AFA5]" "text-[#4A4943]"))}
                                         (:title init))))))))
