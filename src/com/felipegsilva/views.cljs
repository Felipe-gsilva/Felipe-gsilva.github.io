(ns com.felipegsilva.views
  (:require
   [com.felipegsilva.components.education :refer [education]]
   [com.felipegsilva.components.experience :refer [experience]]
   [com.felipegsilva.components.footer :refer [footer]]
   [com.felipegsilva.components.masthead :refer [masthead]]
   [com.felipegsilva.components.nav-rail :refer [nav-rail]]
   [com.felipegsilva.components.projects :refer [projects]]
   [com.felipegsilva.components.research :refer [research]]
   [com.felipegsilva.i18n :as i18n]
   [helix.core :refer [defnc $ <>]]
   [helix.dom :as d]
   [helix.hooks :as hooks]
   [refx.alpha :as refx]))

(defnc home
  "Portfolio home page" []
  (let [theme (or (refx/use-sub [:app/theme]) "dark")
        lang (or (refx/use-sub [:app/lang]) "en")
        dark? (= theme "dark")
        progress-ref (hooks/use-ref nil)
        active-ref (hooks/use-ref "top")
        [active-section set-active-section!] (hooks/use-state "top")]

    ;; Persist theme and toggle root .dark class
    (hooks/use-effect
      [theme]
      (when (or (= theme "dark") (= theme "light"))
        (try (.setItem js/localStorage "theme" theme) (catch :default _ nil))
        (let [class-list (.. js/document -documentElement -classList)]
          (if (= theme "dark")
            (.add class-list "dark")
            (.remove class-list "dark")))))

    ;; Persist language and sync document lang + title
    (hooks/use-effect
      [lang]
      (try (.setItem js/localStorage "lang" lang) (catch :default _ nil))
      (set! (.. js/document -documentElement -lang) (if (= lang "pt") "pt-BR" "en"))
      (set! (.-title js/document) (get-in (i18n/get-copy lang) [:meta :title])))

    ;; 1.5px reading progress hairline + deterministic ScrollSpy
    (hooks/use-effect
      :once
      (let [root (.-documentElement js/document)
            section-ids ["top" "experience" "research" "projects" "education"]
            compute-active (fn []
                             (let [scroll-y (or (.-scrollY js/window) 0)
                                   win-h (or (.-innerHeight js/window) 800)
                                   doc-h (.-scrollHeight root)
                                   cutoff (* win-h 0.35)]
                               (cond
                                 (< scroll-y 60) "top"
                                 (>= (+ scroll-y win-h) (- doc-h 48)) "education"
                                 :else
                                 (reduce
                                  (fn [acc id]
                                    (if-let [el (.getElementById js/document id)]
                                      (if (<= (.-top (.getBoundingClientRect el)) cutoff)
                                        id
                                        acc)
                                      acc))
                                  "top"
                                  section-ids))))
            on-scroll (fn []
                        (when-let [bar @progress-ref]
                          (let [doc-h (- (.-scrollHeight root) (.-innerHeight js/window))
                                ratio (if (pos? doc-h)
                                        (min 1 (max 0 (/ (.-scrollY js/window) doc-h)))
                                        0)]
                            (set! (.. bar -style -transform) (str "scaleX(" ratio ")"))))
                        (let [next-id (compute-active)]
                          (when (not= next-id @active-ref)
                            (reset! active-ref next-id)
                            (set-active-section! next-id))))]
        (.addEventListener js/window "scroll" on-scroll #js {:passive true})
        (.addEventListener js/window "resize" on-scroll #js {:passive true})
        (on-scroll)
        (fn []
          (.removeEventListener js/window "scroll" on-scroll)
          (.removeEventListener js/window "resize" on-scroll))))

    (<>
     (d/div {:class (str "relative min-h-screen w-full font-sans overflow-x-clip transition-colors duration-200 "
                         (if dark?
                           "bg-[#0E0E0D] text-[#EFECE5]"
                           "bg-[#FAF9F5] text-[#141412]"))}

            ;; Razor-thin scroll reading progress hairline
            (d/div {:class "fixed top-0 left-0 right-0 h-[1.5px] z-50 pointer-events-none"}
                   (d/div {:ref progress-ref
                           :style {:transform "scaleX(0)"
                                   :transformOrigin "0% 50%"}
                           :class (str "h-full w-full "
                                       (if dark? "bg-[#D96B52]/90" "bg-[#B8432E]/90"))}))

            ;; 1) Full-page archival drafting crosshair grid
            (d/div {:aria-hidden "true"
                    :class (str "pointer-events-none fixed inset-0 z-0 "
                                (if dark? "drafting-grid-dark" "drafting-grid-light"))})

            ;; 2) Wandering illuminated vermilion grid
            (d/div {:aria-hidden "true"
                    :class (str "pointer-events-none fixed inset-0 z-0 "
                                (if dark? "lit-grid-dark" "lit-grid-light"))})

            ;; 3) Soft wide optical light ribbons
            (d/div {:aria-hidden "true"
                    :class "pointer-events-none fixed inset-0 z-0 overflow-hidden"}
                   (d/div {:class (str "light-ribbon "
                                       (if dark? "light-ribbon-1-dark" "light-ribbon-1-light"))})
                   (d/div {:class (str "light-ribbon "
                                       (if dark? "light-ribbon-2-dark" "light-ribbon-2-light"))}))

            ;; 4) Subtle paper/film grain to eliminate gradient banding
            (d/div {:aria-hidden "true"
                    :class (str "pointer-events-none fixed inset-0 z-0 grain-overlay "
                                (if dark? "opacity-[0.032]" "opacity-[0.025]"))})

            ;; Vertical Left Nav Rail (xl+) & Sticky Compact Mobile/Tablet Bar (< xl)
            ($ nav-rail {:lang lang
                         :is-dark? dark?
                         :active-section active-section})

            ;; Main editorial monograph container
            (d/div {:class "relative z-10 max-w-[920px] mx-auto px-6 sm:px-10"}
                   ($ masthead {:lang lang :is-dark? dark?})
                   (d/main {}
                           ($ experience {:lang lang :is-dark? dark?})
                           ($ research {:lang lang :is-dark? dark?})
                           ($ projects {:lang lang :is-dark? dark?})
                           ($ education {:lang lang :is-dark? dark?}))
                   ($ footer {:lang lang :is-dark? dark?}))))))
