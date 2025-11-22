(ns todo.backend.core

  (:require [ring.adapter.jetty :as jetty]
          [reitit.ring :as ring]
          [ring.middleware.json :refer [wrap-json-response wrap-json-body]]
          [ring.middleware.keyword-params :refer [wrap-keyword-params]]
          [ring.middleware.params :refer [wrap-params]]
          [ring.middleware.cors :refer [wrap-cors]]
          [todo.backend.handler :as handler]
          [todo.backend.db :as db]
          )


  (:gen-class))

;; --- 1. Definição das Rotas ---
;; Criamos um roteador Reitit.
;; Dizemos a ele que a URL "/api/hello", quando acessada
;; com o método :get, deve executar nossa função handler/hello-handler.
(def app-routes
  (ring/router
   ;; Aninhamos tudo sob "/api"
   ["/api"
    ["/hello" {:get {:handler handler/hello-handler}}]

    ["/todos"
     {:get {:handler handler/list-todos-handler}
      :post {:handler handler/create-todo-handler}}]

    ["/todos/:id/toggle"
     {:post {:handler handler/toggle-todo-handler}}]]
   ))

;; --- 2. Definição da Aplicação (App) ---
(def app
  (ring/ring-handler
   app-routes ;; Nossas rotas
   (ring/create-default-handler) ;; Um handler padrão para 404 (Not Found)

   {:middleware [
                ;; Ele deve ser o primeiro da lista
                [wrap-cors :access-control-allow-origin [#"http://localhost:8000"]
                            :access-control-allow-methods [:get :post :put :delete]]

                 ;; 1. Converte a *resposta* (nosso mapa) em JSON
                 wrap-json-response

                 ;; 2. Converte o *corpo* da requisição (JSON)
                 ;;    e o coloca em :body
                 [wrap-json-body {:keywords? true}]

                 ;; 3. Converte chaves de string "foo" para :keywords :foo
                 ;;    (Necessário para o wrap-json-body)
                 wrap-keyword-params

                 ;; 4. Habilita a leitura de parâmetros de URL (ex: /user?id=1)
                 wrap-params
                ]}))

;; --- 3. Função para Iniciar o Servidor ---
;; Uma função auxiliar que inicia o Jetty.
(defn start-server [port]
  (println (str "Servidor iniciado na porta " port))
  ;; #'app é a forma de passar a "var" da nossa app para o Jetty
  ;; :join? false é importante para não bloquear o terminal.
  (jetty/run-jetty #'app {:port port :join? false}))

;; --- 4. Ponto de Entrada Principal (-main) ---
;; Esta é a função que o alias :run (do deps.edn) procura.
(defn -main [& args]
  (let [port (Integer/parseInt (or (first args) "3000"))]
    (db/initialize-database!) ;; Garante que o banco de dados exista
    (start-server port)))
