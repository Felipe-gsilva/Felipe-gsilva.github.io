(ns com.felipegsilva.components.education
  (:require
   [com.felipegsilva.components.reveal :refer [reveal]]
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc $ <>]]
   [helix.dom :as d]))

(defnc education [{:keys [lang is-dark?]}]
  (let [copy (i18n/get-copy lang)
        edu (:education copy)
        skills (:skills copy)
        comm (:community copy)
        rule-class (if is-dark? "border-[#3A3932]" "border-[#C7C2B5]")
        divide-class (if is-dark? "divide-[#302F29]" "divide-[#D2CEC1]")]
    (<>
     ;; Education Row (1/3 + 2/3)
     (d/section {:id "education"
                 :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t " rule-class)}
                (d/div {:class "md:col-span-4"}
                       (d/h2 {:class (str "text-sm font-bold tracking-wide "
                                          (if is-dark? "text-[#E6E2D8]" "text-[#1F1E1B]"))}
                             (:label edu)))
                (d/div {:class (str "md:col-span-8 divide-y " divide-class)}
                       (map-indexed
                        (fn [idx {:keys [id degree institution period detail-label detail]}]
                          ($ reveal {:key id
                                     :delay-ms (* idx 65)
                                     :class "py-5 first:pt-0 last:pb-0"}
                             (d/article {:class "space-y-2"}
                                        (d/div {:class "flex flex-col sm:flex-row sm:items-baseline sm:justify-between gap-1"}
                                               (d/div {:class "flex flex-wrap items-baseline gap-x-2"}
                                                      (d/h3 {:class (str "font-bold text-[17px] sm:text-[18px] "
                                                                         (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                                                            degree)
                                                      (d/span {:class (str "text-[15.5px] font-medium "
                                                                           (if is-dark? "text-[#E0DCD2]" "text-[#262521]"))}
                                                              (str "· " institution)))
                                               (d/span {:class (str "font-mono font-medium text-[13px] tabular-nums flex-shrink-0 "
                                                                    (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                                       period))
                                        (d/p {:class (str "text-[15.5px] sm:text-base font-medium leading-[1.72] max-w-[62ch] "
                                                          (if is-dark? "text-[#EFECE4]" "text-[#1A1917]"))}
                                             (d/span {:class (str "font-bold mr-1.5 "
                                                                  (if is-dark? "text-[#FFFFFF]" "text-[#090908]"))}
                                                     detail-label)
                                             detail))))
                        (:degrees edu))))

     ;; Skills Table Row (1/3 + 2/3)
     (d/section {:id "skills"
                 :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t " rule-class)}
                (d/div {:class "md:col-span-4"}
                       (d/h2 {:class (str "text-sm font-bold tracking-wide "
                                          (if is-dark? "text-[#E6E2D8]" "text-[#1F1E1B]"))}
                             (:label skills)))
                (d/div {:class (str "md:col-span-8 divide-y " divide-class)}
                       (map-indexed
                        (fn [idx {:keys [id label items]}]
                          ($ reveal {:key id
                                     :delay-ms (* idx 50)
                                     :class "py-4 first:pt-0 last:pb-0"}
                             (d/div {:class "grid grid-cols-1 sm:grid-cols-12 gap-1 sm:gap-4 items-baseline"}
                                    (d/span {:class (str "sm:col-span-4 font-mono font-semibold text-[13px] "
                                                         (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                            label)
                                    (d/span {:class (str "sm:col-span-8 text-[15.5px] sm:text-base font-medium leading-[1.68] "
                                                         (if is-dark? "text-[#F5F2EB]" "text-[#141311]"))}
                                            items))))
                        (:groups skills))))

     ;; Community Row (1/3 + 2/3)
     (d/section {:id "community"
                 :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t " rule-class)}
                (d/div {:class "md:col-span-4"}
                       (d/h2 {:class (str "text-sm font-bold tracking-wide "
                                          (if is-dark? "text-[#E6E2D8]" "text-[#1F1E1B]"))}
                             (:label comm)))
                (d/div {:class "md:col-span-8"}
                       ($ reveal {}
                          (d/div {:class "space-y-2"}
                                 (d/div {:class "flex flex-col sm:flex-row sm:items-baseline sm:justify-between gap-1"}
                                        (d/div {:class "flex flex-wrap items-baseline gap-x-2"}
                                               (d/a {:href (:url comm)
                                                     :target "_blank"
                                                     :rel "noopener noreferrer"
                                                     :class (str "font-serif font-bold text-[1.25rem] underline decoration-1 underline-offset-4 transition-colors "
                                                                 (if is-dark?
                                                                   "text-[#FFFFFF] decoration-[#8A867A] hover:text-[#EB7B62] hover:decoration-[#EB7B62]"
                                                                   "text-[#090908] decoration-[#8A8577] hover:text-[#A8321D] hover:decoration-[#A8321D]"))}
                                                    (str (:name comm) " ↗"))
                                               (d/span {:class (str "text-[15.5px] font-medium "
                                                                    (if is-dark? "text-[#E6E2D8]" "text-[#22211D]"))}
                                                       (str "— " (:role comm))))
                                        (d/span {:class (str "font-mono font-medium text-[13px] tabular-nums "
                                                             (if is-dark? "text-[#D0CCC1]" "text-[#383731]"))}
                                                (:period comm)))
                                 (d/p {:class (str "text-[15.5px] sm:text-base font-medium leading-[1.72] max-w-[60ch] "
                                                   (if is-dark? "text-[#EFECE4]" "text-[#1A1917]"))}
                                      (:description comm)))))))))
