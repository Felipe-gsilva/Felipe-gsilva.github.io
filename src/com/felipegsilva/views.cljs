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
        crisp-grid-ref (hooks/use-ref nil)
        blurred-grid-ref (hooks/use-ref nil)
        light-layer-ref (hooks/use-ref nil)
        header-glow-ref (hooks/use-ref nil)
        veil-ref (hooks/use-ref nil)
        raf-ref (hooks/use-ref nil)
        active-ref (hooks/use-ref "top")
        [active-section set-active-section!] (hooks/use-state "top")
        scrolled-ref (hooks/use-ref false)
        [scrolled? set-scrolled!] (hooks/use-state false)]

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

    ;; GPU-composited scroll progress, pre-blurred background cross-fade & ScrollSpy (rAF-throttled)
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
            apply-scroll (fn []
                           (reset! raf-ref nil)
                           (let [scroll-y (or (.-scrollY js/window) 0)
                                 doc-h (- (.-scrollHeight root) (.-innerHeight js/window))
                                 ratio (if (pos? doc-h)
                                         (min 1 (max 0 (/ scroll-y doc-h)))
                                         0)
                                 ;; Smoothstep across 0 -> 720px: stays crisp in header, melts smoothly into pre-blurred layer
                                 raw-t (min 1 (max 0 (/ scroll-y 720)))
                                 t (* raw-t raw-t (- 3 (* 2 raw-t)))
                                 crisp-opacity (- 1 t)
                                 blurred-opacity t
                                 ribbon-opacity (- 1 (* t 0.55))
                                 hero-glow-opacity (- 1 (* t 0.88))
                                 veil-opacity (+ 0.14 (* t 0.86))
                                 now-scrolled? (> scroll-y 24)]
                             (when-let [bar @progress-ref]
                               (set! (.. bar -style -transform) (str "scaleX(" ratio ")")))
                             (when-let [cg @crisp-grid-ref]
                               (set! (.. cg -style -opacity) (.toFixed crisp-opacity 3)))
                             (when-let [bg @blurred-grid-ref]
                               (set! (.. bg -style -opacity) (.toFixed blurred-opacity 3)))
                             (when-let [ll @light-layer-ref]
                               (set! (.. ll -style -opacity) (.toFixed ribbon-opacity 3)))
                             (when-let [hg @header-glow-ref]
                               (set! (.. hg -style -opacity) (.toFixed hero-glow-opacity 3)))
                             (when-let [vl @veil-ref]
                               (set! (.. vl -style -opacity) (.toFixed veil-opacity 3)))
                             (when (not= now-scrolled? @scrolled-ref)
                               (reset! scrolled-ref now-scrolled?)
                               (set-scrolled! now-scrolled?)))
                           (let [next-id (compute-active)]
                             (when (not= next-id @active-ref)
                               (reset! active-ref next-id)
                               (set-active-section! next-id))))
            on-scroll (fn []
                        (when-not @raf-ref
                          (reset! raf-ref (.requestAnimationFrame js/window apply-scroll))))]
        (.addEventListener js/window "scroll" on-scroll #js {:passive true})
        (.addEventListener js/window "resize" on-scroll #js {:passive true})
        (apply-scroll)
        (fn []
          (when-let [id @raf-ref]
            (.cancelAnimationFrame js/window id))
          (.removeEventListener js/window "scroll" on-scroll)
          (.removeEventListener js/window "resize" on-scroll))))

    (<>
     (d/div {:class (str "relative min-h-screen w-full font-sans overflow-x-clip transition-colors duration-200 "
                         (if dark?
                           "bg-[#0E0E0D] text-[#FAF8F4]"
                           "bg-[#FAF9F5] text-[#0A0A09]"))}

            ;; Razor-thin scroll reading progress hairline
            (d/div {:class "fixed top-0 left-0 right-0 h-[2px] z-50 pointer-events-none"}
                   (d/div {:ref progress-ref
                           :style {:transform "scaleX(0)"
                                   :transformOrigin "0% 50%"}
                           :class (str "h-full w-full "
                                       (if dark? "bg-[#EB7B62]/95" "bg-[#A8321D]/95"))}))

            ;; 1) Crisp living morphing micro-glyphs + header vermilion spotlight (fades out on scroll via GPU opacity)
            (d/div {:ref crisp-grid-ref
                    :aria-hidden "true"
                    :style {:opacity "1"}
                    :class "pointer-events-none fixed inset-0 z-0 overflow-hidden will-change-[opacity]"}
                   (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-a1 "
                                       (if dark? "glyph-a1-dark" "glyph-a1-light"))})
                   (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-a2 "
                                       (if dark? "glyph-a2-dark" "glyph-a2-light"))})
                   (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-b1 "
                                       (if dark? "glyph-b1-dark" "glyph-b1-light"))})
                   (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-b2 "
                                       (if dark? "glyph-b2-dark" "glyph-b2-light"))})
                   ;; Static radial header spotlight on vermilion morphing glyphs (zero mask-position repaints)
                   (d/div {:class "absolute inset-0 lit-grid-mask"}
                          (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-a1 "
                                              (if dark? "lit-a1-dark" "lit-a1-light"))})
                          (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-a2 "
                                              (if dark? "lit-a2-dark" "lit-a2-light"))})
                          (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-b1 "
                                              (if dark? "lit-b1-dark" "lit-b1-light"))})
                          (d/div {:class (str "absolute inset-0 glyph-tile glyph-cycle-b2 "
                                              (if dark? "lit-b2-dark" "lit-b2-light"))})))

            ;; 2) Pre-blurred depth-of-field micro-glyphs (baked into 128x128 tile; cross-fades in on scroll at 0 blur cost!)
            (d/div {:ref blurred-grid-ref
                    :aria-hidden "true"
                    :style {:opacity "0"}
                    :class (str "pointer-events-none fixed inset-0 z-0 "
                                (if dark? "glyph-blurred-dark" "glyph-blurred-light"))})

            ;; 3) Strengthened header ambient glow + transform-only drifting optical ribbons (no CSS blur filter!)
            (d/div {:ref header-glow-ref
                    :aria-hidden "true"
                    :style {:opacity "1"}
                    :class (str "pointer-events-none fixed inset-0 z-0 "
                                (if dark? "header-glow-dark" "header-glow-light"))})

            (d/div {:ref light-layer-ref
                    :aria-hidden "true"
                    :style {:opacity "1"}
                    :class "pointer-events-none fixed inset-0 z-0 overflow-hidden"}
                   (d/div {:class (str "light-ribbon "
                                       (if dark? "light-ribbon-1-dark" "light-ribbon-1-light"))})
                   (d/div {:class (str "light-ribbon "
                                       (if dark? "light-ribbon-2-dark" "light-ribbon-2-light"))}))

            ;; 4) Feathered reading veil (subtle in header, intensifies on scroll for effortless body readability)
            (d/div {:ref veil-ref
                    :aria-hidden "true"
                    :style {:opacity "0.14"}
                    :class (str "pointer-events-none fixed inset-0 z-[1] "
                                (if dark? "reading-veil-dark" "reading-veil-light"))})

            ;; Vertical Left Nav Rail (xl+) & Seamless Sticky Mobile/Tablet Bar (< xl)
            ($ nav-rail {:lang lang
                         :is-dark? dark?
                         :active-section active-section
                         :scrolled? scrolled?})

            ;; Main editorial monograph container
            (d/div {:class "relative z-10 max-w-[960px] mx-auto px-6 sm:px-10"}
                   ($ masthead {:lang lang :is-dark? dark?})
                   (d/main {}
                           ($ experience {:lang lang :is-dark? dark?})
                           ($ research {:lang lang :is-dark? dark?})
                           ($ projects {:lang lang :is-dark? dark?})
                           ($ education {:lang lang :is-dark? dark?}))
                   ($ footer {:lang lang :is-dark? dark?}))))))
