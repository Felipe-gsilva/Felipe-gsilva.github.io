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
                       "md:group-hover/list:opacity-75 md:hover:!opacity-100")
        content (d/div {:class "space-y-2"}
                       ;; Title + Subtitle + Year/Arrow
                       (d/div {:class "flex items-baseline justify-between gap-4"}
                              (d/div {:class "flex flex-wrap items-baseline gap-x-2.5 min-w-0"}
                                     (d/h3 {:class (str "font-bold text-[17px] sm:text-[18px] transition-colors "
                                                        (if url
                                                          (if is-dark?
                                                            "text-[#FFFFFF] group-hover:text-[#EB7B62]"
                                                            "text-[#090908] group-hover:text-[#A8321D]")
                                                          (if is-dark? "text-[#FFFFFF]" "text-[#090908]")))}
                                           name)
                                     (d/span {:class (str "text-[14px] font-medium "
                                                          (if is-dark? "text-[#E0DCD2]" "text-[#262521]"))}
                                             subtitle))
                              (d/div {:class "flex items-baseline gap-2.5 flex-shrink-0 font-mono font-medium text-[13px] tabular-nums"}
                                     (when private?
                                       (d/span {:class (if is-dark? "text-[#D0CCC1]" "text-[#383731]")}
                                               (str "[" private-label "]")))
                                     (d/span {:class (if is-dark? "text-[#D0CCC1]" "text-[#383731]")}
                                             year)
                                     (when url
                                       (d/span {:class (str "inline-block transition-transform duration-150 group-hover:translate-x-0.5 group-hover:-translate-y-0.5 "
                                                            (if is-dark?
                                                              "text-[#E0DCD2] group-hover:text-[#EB7B62]"
                                                              "text-[#262521] group-hover:text-[#A8321D]"))}
                                               "↗"))))

                       ;; Concise description
                       (d/p {:class (str "text-[15.5px] sm:text-base font-medium leading-[1.72] max-w-[60ch] "
                                         (if is-dark? "text-[#EFECE4]" "text-[#1A1917]"))}
                            description)

                       ;; Monospace stack line
                       (d/p {:class (str "font-mono font-medium text-[12.5px] pt-0.5 "
                                         (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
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
                            (if is-dark? "border-[#3A3932]" "border-[#C7C2B5]"))}
               ;; Left 1/3 Label + High-contrast Typographic Filter
               (d/div {:class "md:col-span-4 space-y-5"}
                      (d/h2 {:class (str "text-sm font-bold tracking-wide "
                                         (if is-dark? "text-[#E6E2D8]" "text-[#1F1E1B]"))}
                            (:label copy))

                      ;; Pure text filter
                      (d/div {:class "flex flex-wrap md:flex-col items-start gap-x-4 gap-y-2.5"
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
                                            :class (str "inline-flex items-baseline gap-2 text-[14px] transition-colors duration-150 "
                                                        (if selected?
                                                          (if is-dark?
                                                            "text-[#FFFFFF] font-bold"
                                                            "text-[#090908] font-bold")
                                                          (if is-dark?
                                                            "text-[#D0CCC1] font-medium hover:text-[#FFFFFF]"
                                                            "text-[#383731] font-medium hover:text-[#090908]")))}
                                           (d/span {:class (str "inline-block w-1.5 h-1.5 rounded-full transition-opacity "
                                                                (if selected?
                                                                  (if is-dark? "bg-[#EB7B62] opacity-100" "bg-[#A8321D] opacity-100")
                                                                  "opacity-0"))})
                                           (d/span {} label)
                                           (d/span {:class "font-mono text-xs tabular-nums opacity-85"}
                                                   (str cnt))))))

                      ;; Subtle GitHub link
                      (d/div {:class "pt-1"}
                             (d/a {:href (:github i18n/shared-links)
                                   :target "_blank"
                                   :rel "noopener noreferrer"
                                   :class (str "font-mono font-semibold text-[13px] underline decoration-1 underline-offset-4 transition-colors "
                                               (if is-dark?
                                                 "text-[#E6E2D8] decoration-[#8A867A] hover:text-[#EB7B62] hover:decoration-[#EB7B62]"
                                                 "text-[#1F1E1B] decoration-[#8A8577] hover:text-[#A8321D] hover:decoration-[#A8321D]"))}
                                  (str (:all-github copy) " ↗"))))

               ;; Right 2/3 Tabular Index List (staggered reveal)
               (d/div {:class (str "md:col-span-8 group/list divide-y "
                                   (if is-dark? "divide-[#302F29]" "divide-[#D2CEC1]"))}
                      (map-indexed
                       (fn [idx project]
                         ($ reveal {:key (:id project)
                                    :delay-ms (* idx 55)
                                    :class "py-5 first:pt-0 last:pb-0"}
                            ($ project-row {:project project
                                            :private-label (:private-label copy)
                                            :is-dark? is-dark?})))
                       filtered-items)))))
