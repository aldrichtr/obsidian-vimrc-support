(ns plugin.core
  (:require ["obsidian" :as obs]))

(def ^:export default
  (let [ctor (fn [app]
               (this-as this
                 (.call obs/Plugin this app)
                 this))]
    (set! (.-prototype ctor) (js/Object.create (.-prototype obs/Plugin)))
    (set! (.. ctor -prototype -onload)
          (fn []
            (js/console.log "Loading Vimrc Support Plugin")))
    (set! (.. ctor -prototype -onunload)
          (fn []
            (js/console.log "Unloading Vimrc Support Plugin")))
    ctor))
