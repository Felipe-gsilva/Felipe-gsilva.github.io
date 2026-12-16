(ns com.felipegsilva.events
  (:require
   [refx.alpha :as refx]))

(defn- query-param [k]
  (try
    (.get (js/URLSearchParams. (.. js/window -location -search)) k)
    (catch :default _ nil)))

(defn- initial-theme []
  (let [q-theme (query-param "theme")
        stored (try (.getItem js/localStorage "theme") (catch :default _ nil))]
    (cond
      (= q-theme "light") "light"
      (= q-theme "dark") "dark"
      (= stored "light") "light"
      (= stored "dark") "dark"
      :else "dark")))

(defn- initial-lang []
  (let [q-lang (query-param "lang")
        stored (try (.getItem js/localStorage "lang") (catch :default _ nil))]
    (cond
      (= q-lang "pt") "pt"
      (= q-lang "en") "en"
      (= stored "pt") "pt"
      (= stored "en") "en"
      :else
      (let [nav-lang (or (and js/navigator (.-language js/navigator)) "en")]
        (if (.startsWith (.toLowerCase nav-lang) "pt")
          "pt"
          "en")))))

(refx/reg-event-db
 :app/initialize-db
 (fn [db _]
   (merge {:current-route nil
           :theme (initial-theme)
           :lang (initial-lang)}
          db)))

(refx/reg-event-db
 :app/set-theme
 (fn [db [_ theme]]
   (assoc db :theme theme)))

(refx/reg-event-db
 :app/set-lang
 (fn [db [_ lang]]
   (assoc db :lang lang)))
