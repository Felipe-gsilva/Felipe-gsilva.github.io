(ns com.felipegsilva.components.reveal
  (:require
   [helix.core :refer [defnc]]
   [helix.dom :as d]
   [helix.hooks :as hooks]))

(defnc reveal [{:keys [children delay-ms class]}]
  (let [el-ref (hooks/use-ref nil)
        ;; :idle = pre-measure; :mount = above fold staggered entrance; :hidden = queued below fold; :visible = scrolled into view
        [phase set-phase!] (hooks/use-state :idle)
        capped-delay (min (or delay-ms 0) 220)]
    (hooks/use-effect
      :once
      (let [node @el-ref]
        (when (and node (exists? js/IntersectionObserver))
          (let [rect (.getBoundingClientRect node)]
            (if (>= (.-top rect) (* (.-innerHeight js/window) 0.96))
              (do
                (set-phase! :hidden)
                (let [observer (js/IntersectionObserver.
                                (fn [entries obs]
                                  (doseq [entry (array-seq entries)]
                                    (when (.-isIntersecting entry)
                                      (set-phase! :visible)
                                      (.unobserve obs (.-target entry)))))
                                #js {:threshold 0.04
                                     :rootMargin "0px 0px -24px 0px"})]
                  (.observe observer node)
                  (fn [] (.disconnect observer))))
              (set-phase! :mount))))))

    (d/div {:ref el-ref
            :style (case phase
                     :mount {:animationDelay (str (+ 180 capped-delay) "ms")}
                     :visible (when (pos? capped-delay)
                                {:transitionDelay (str capped-delay "ms")})
                     nil)
            :class (str (case phase
                          :mount "reveal-mount "
                          :hidden "reveal-base "
                          :visible "reveal-base reveal-visible "
                          "")
                        (or class ""))}
           children)))
