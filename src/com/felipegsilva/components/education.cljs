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
        rule-class (if is-dark? "border-[#282824]" "border-[#DDDAD0]")
        divide-class (if is-dark? "divide-[#22221E]" "divide-[#E4E1D8]")]
    (<>
     ;; Education Row (1/3 + 2/3)
     (d/section {:id "education"
                 :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t " rule-class)}
                (d/div {:class "md:col-span-4"}
                       (d/h2 {:class (str "text-xs font-medium tracking-wide "
                                          (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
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
                                                      (d/h3 {:class (str "font-medium text-[15px] "
                                                                         (if is-dark? "text-[#EFECE5]" "text-[#141412]"))}
                                                            degree)
                                                      (d/span {:class (str "text-sm "
                                                                           (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                                                              (str "· " institution)))
                                               (d/span {:class (str "font-mono text-xs tabular-nums flex-shrink-0 "
                                                                    (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                                                       period))
                                        (d/p {:class (str "text-sm leading-[1.68] max-w-[60ch] "
                                                          (if is-dark? "text-[#B2AFA5]" "text-[#4A4943]"))}
                                             (d/span {:class (str "font-medium mr-1.5 "
                                                                  (if is-dark? "text-[#D4D1C7]" "text-[#22211E]"))}
                                                     detail-label)
                                             detail))))
                        (:degrees edu))))

     ;; Skills Table Row (1/3 + 2/3)
     (d/section {:id "skills"
                 :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t " rule-class)}
                (d/div {:class "md:col-span-4"}
                       (d/h2 {:class (str "text-xs font-medium tracking-wide "
                                          (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                             (:label skills)))
                (d/div {:class (str "md:col-span-8 divide-y " divide-class)}
                       (map-indexed
                        (fn [idx {:keys [id label items]}]
                          ($ reveal {:key id
                                     :delay-ms (* idx 50)
                                     :class "py-3.5 first:pt-0 last:pb-0"}
                             (d/div {:class "grid grid-cols-1 sm:grid-cols-12 gap-1 sm:gap-4 items-baseline"}
                                    (d/span {:class (str "sm:col-span-4 font-mono text-xs "
                                                         (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                                            label)
                                    (d/span {:class (str "sm:col-span-8 text-sm leading-[1.65] "
                                                         (if is-dark? "text-[#CBC8BE]" "text-[#2D2C28]"))}
                                            items))))
                        (:groups skills))))

     ;; Community Row (1/3 + 2/3)
     (d/section {:id "community"
                 :class (str "grid grid-cols-1 md:grid-cols-12 gap-y-6 md:gap-x-8 py-14 border-t " rule-class)}
                (d/div {:class "md:col-span-4"}
                       (d/h2 {:class (str "text-xs font-medium tracking-wide "
                                          (if is-dark? "text-[#9A978E]" "text-[#5F5D56]"))}
                             (:label comm)))
                (d/div {:class "md:col-span-8"}
                       ($ reveal {}
                          (d/div {:class "space-y-2"}
                                 (d/div {:class "flex flex-col sm:flex-row sm:items-baseline sm:justify-between gap-1"}
                                        (d/div {:class "flex flex-wrap items-baseline gap-x-2"}
                                               (d/a {:href (:url comm)
                                                     :target "_blank"
                                                     :rel "noopener noreferrer"
                                                     :class (str "font-serif text-lg underline decoration-1 underline-offset-4 transition-colors "
                                                                 (if is-dark?
                                                                   "text-[#EFECE5] decoration-[#3D3C37] hover:text-[#D96B52] hover:decoration-[#D96B52]"
                                                                   "text-[#141412] decoration-[#C8C4B8] hover:text-[#B8432E] hover:decoration-[#B8432E]"))}
                                                    (str (:name comm) " ↗"))
                                               (d/span {:class (str "text-sm "
                                                                    (if is-dark? "text-[#A8A59B]" "text-[#5F5D56]"))}
                                                       (str "— " (:role comm))))
                                        (d/span {:class (str "font-mono text-xs tabular-nums "
                                                             (if is-dark? "text-[#8E8B82]" "text-[#5F5D56]"))}
                                                (:period comm)))
                                 (d/p {:class (str "text-sm leading-[1.68] max-w-[58ch] "
                                                   (if is-dark? "text-[#B2AFA5]" "text-[#4A4943]"))}
                                      (:description comm)))))))))
