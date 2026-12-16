(ns com.felipegsilva.components.projects
  (:require
   [com.felipegsilva.components.reveal :refer [reveal]]
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc $]]
   [helix.dom :as d]
   [helix.hooks :as hooks]))

(defnc project-row [{:keys [project private-label is-dark?]}]
  (let [{:keys [name subtitle year url private? description stack]} project
        row-class (str "group block transition-opacity duration-200 "
                       "md:group-hover/list:opacity-45 md:hover:!opacity-100")
        content (d/div {:class "space-y-1.5"}
                       ;; Title + Subtitle + Year/Arrow
                       (d/div {:class "flex items-baseline justify-between gap-4"}
                              (d/div {:class "flex flex-wrap items-baseline gap-x-2 min-w-0"}
                                     (d/h3 {:class (str "font-medium text-[15px] transition-colors "
                                                        (if url
                                                          (if is-dark?
                                                            "text-[#EFECE5] group-hover:text-[#D96B52]"
                                                            "text-[#141412] group-hover:text-[#B8432E]")
                                                          (if is-dark? "text-[#EFECE5]" "text-[#141412]")))}
                                           name)
                                     (d/span {:class (str "text-xs "
                                                          (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                                             subtitle))
                              (d/div {:class "flex items-baseline gap-2.5 flex-shrink-0 font-mono text-xs tabular-nums"}
                                     (when private?
                                       (d/span {:class (if is-dark? "text-[#8E8B82]" "text-[#6B6961]")}
                                               (str "[" private-label "]")))
                                     (d/span {:class (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]")}
                                             year)
                                     (when url
                                       (d/span {:class (str "inline-block transition-transform duration-150 group-hover:translate-x-0.5 group-hover:-translate-y-0.5 "
                                                            (if is-dark?
                                                              "text-[#8E8B82] group-hover:text-[#D96B52]"
                                                              "text-[#6B6961] group-hover:text-[#B8432E]"))}
                                               "↗"))))

                       ;; Concise description
                       (d/p {:class (str "text-sm leading-[1.68] max-w-[58ch] "
                                         (if is-dark? "text-[#B2AFA5]" "text-[#4A4943]"))}
                            description)

                       ;; Monospace stack line
                       (d/p {:class (str "font-mono text-[11px] pt-0.5 "
                                         (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                            stack))]
    (if url
      (d/a {:href url
            :target "_blank"
            :rel "noopener noreferrer"
            :class row-class}
           content)
      (d/article {:class row-class}
                 content))))

(defnc projects [{:keys [lang is-dark?]}]
  (let [copy (:projects (i18n/get-copy lang))
        [active-filter set-active-filter!] (hooks/use-state :all)
        all-items (:items copy)
        filtered-items (if (= active-filter :all)
                         all-items
                         (filter (fn [item]
                                   (some #(= % active-filter) (:categories item)))
                                 all-items))]
    (d/section {:id "projects"
                :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t "
                            (if is-dark? "border-[#282824]" "border-[#DDDAD0]"))}
               ;; Left 1/3 Label + High-contrast Typographic Filter
               (d/div {:class "md:col-span-4 space-y-5"}
                      (d/h2 {:class (str "text-xs font-medium tracking-wide "
                                         (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                            (:label copy))

                      ;; Pure text filter
                      (d/div {:class "flex flex-wrap md:flex-col items-start gap-x-4 gap-y-2"
                              :role "tablist"
                              :aria-label "Filter projects"}
                             (for [{:keys [id label]} (:filters copy)]
                               (let [selected? (= active-filter id)
                                     cnt (if (= id :all)
                                           (count all-items)
                                           (count (filter (fn [it] (some #(= % id) (:categories it))) all-items)))]
                                 (d/button {:key (name id)
                                            :type "button"
                                            :role "tab"
                                            :aria-selected selected?
                                            :on-click #(set-active-filter! id)
                                            :class (str "inline-flex items-baseline gap-2 text-xs transition-colors duration-150 "
                                                        (if selected?
                                                          (if is-dark?
                                                            "text-[#EFECE5] font-medium"
                                                            "text-[#141412] font-medium")
                                                          (if is-dark?
                                                            "text-[#8E8B82] hover:text-[#EFECE5]"
                                                            "text-[#5F5D56] hover:text-[#141412]")))}
                                           (d/span {:class (str "inline-block w-1.5 h-1.5 rounded-full transition-opacity "
                                                                (if selected?
                                                                  (if is-dark? "bg-[#D96B52] opacity-100" "bg-[#B8432E] opacity-100")
                                                                  "opacity-0"))})
                                           (d/span {} label)
                                           (d/span {:class "font-mono text-[10px] tabular-nums opacity-75"}
                                                   (str cnt))))))

                      ;; Subtle GitHub link
                      (d/div {:class "pt-1"}
                             (d/a {:href (:github i18n/shared-links)
                                   :target "_blank"
                                   :rel "noopener noreferrer"
                                   :class (str "font-mono text-[11px] underline decoration-1 underline-offset-4 transition-colors "
                                               (if is-dark?
                                                 "text-[#9A978E] decoration-[#3A3934] hover:text-[#D96B52] hover:decoration-[#D96B52]"
                                                 "text-[#5F5D56] decoration-[#C8C4B8] hover:text-[#B8432E] hover:decoration-[#B8432E]"))}
                                  (str (:all-github copy) " ↗"))))

               ;; Right 2/3 Tabular Index List (staggered reveal)
               (d/div {:class (str "md:col-span-8 group/list divide-y "
                                   (if is-dark? "divide-[#22221E]" "divide-[#E4E1D8]"))}
                      (map-indexed
                       (fn [idx project]
                         ($ reveal {:key (:id project)
                                    :delay-ms (* idx 55)
                                    :class "py-5 first:pt-0 last:pb-0"}
                            ($ project-row {:project project
                                            :private-label (:private-label copy)
                                            :is-dark? is-dark?})))
                       filtered-items)))))
