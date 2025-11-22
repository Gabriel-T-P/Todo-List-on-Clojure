# 📝 Todo List em Clojure --- Projeto da Unidade 2

------------------------------------------------------------------------

## 👤 Aluno

**Gabriel Thiago Tavares Ribeiro (2023027671)**

------------------------------------------------------------------------

## 📚 Tutorial Base

Este projeto foi desenvolvido seguindo o tutorial:

**Tutorial Clojure/ClojureScript: Construindo uma Aplicação Persistente
e Reativa**\
🔗
https://www.notion.so/Tutorial-Clojure-ClojureScript-Construindo-uma-Aplica-o-Persistente-e-Reativa-2a5cce975093807aa9f0f0cb0cf69645?pvs=21

------------------------------------------------------------------------

## 🧾 Sobre o Projeto

Este repositório implementa uma aplicação **Todo List full-stack**
utilizando Clojure no backend e ClojureScript (Reagent) no frontend,
seguindo arquitetura funcional e incremental.

O projeto replica o processo completo abordado no tutorial, incluindo:

-   Servidor backend em Clojure (Jetty + Reitit)
-   API REST para gerenciamento de *todos*
-   Persistência com SQLite (via `next.jdbc`)
-   Frontend reativo em Reagent
-   Build com Shadow-CLJS
-   Funcionalidades completas de criar, listar e marcar (toggle)

------------------------------------------------------------------------

## ⚙️ Tecnologias Utilizadas

-   **Clojure**
-   **ClojureScript**
-   **Reagent**
-   **Reitit** (roteamento)
-   **Jetty** (servidor)
-   **next.jdbc** (acesso ao banco)
-   **SQLite** (persistência)
-   **Shadow-CLJS** (build e integração frontend)
-   **Git** (controle de versão)

------------------------------------------------------------------------

## 🚀 Como Rodar o Projeto

A seguir estão as instruções necessárias para baixar, instalar
dependências e executar a aplicação localmente.

### 📦 Pré-requisitos

Antes de iniciar, certifique-se de ter instalado:

-   **Java JDK 17+**
-   **Clojure CLI (`clj`)**
-   **Node.js + npm**
-   **SQLite**
-   **Git**

------------------------------------------------------------------------

### 🛠️ Clonando o Repositório

``` bash
git clone https://github.com/Gabriel-T-P/Todo-List-on-Clojure.git
cd Todo-List-on-Clojure
```

------------------------------------------------------------------------

### 📚 Instalando Dependências do Frontend

``` bash
npm install
```

------------------------------------------------------------------------

## ▶️ Execução da Aplicação

A aplicação usa **dois servidores**:
- Backend em Clojure
- Frontend em ClojureScript

Abra dois terminais separados.

------------------------------------------------------------------------

### **Terminal 1 --- Backend Clojure**

``` bash
clj -M:run
```

Isso iniciará o servidor Jetty com a API REST.

------------------------------------------------------------------------

### **Terminal 2 --- Frontend ClojureScript**

``` bash
npx shadow-cljs watch app
```

Após a compilação, abra no navegador:

    http://localhost:8000

------------------------------------------------------------------------

## 📸 Screenshots

<img width="886" height="518" alt="image" src="https://github.com/user-attachments/assets/162ddc47-5b17-42e4-afdb-2e14771beafc" />
