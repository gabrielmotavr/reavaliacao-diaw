# 🎁 Projeto Amigo Secreto DIAW 2026

Aplicação **Full Stack** para o amigo secreto da turma: o front-end em **React + Vite** consome uma API REST feita em **Spring Boot**. O usuário cadastra e remove participantes, realiza o sorteio e cada pessoa revela quem tirou. **Não há banco de dados**: os participantes e o resultado do sorteio ficam em memória no back-end.

```mermaid
flowchart LR
    A["🖥️ Front<br/>React + Vite<br/>localhost:5173"] -- "fetch → HTTP + JSON<br/>GET, POST, DELETE" --> B["☕ Back<br/>Spring Boot<br/>localhost:8080"]
    B -- "dados em memória<br/>(sem banco)" --> C[("🧠 AmigoSecretoService")]
```

---

### Captura de Tela

- **Home**: Exibe o cabeçalho com o presente, o título **Amigo Secreto 2026**, o menu (Início, Participantes, Sorteio) e o selo **API online / API offline**, que consulta o back-end a cada 5 segundos. Logo abaixo aparece o Papai Noel João Paulo (de gorro, claro) com um balão de fala e os botões **Ver participantes** e **Ir para o sorteio**. No fim da página, os 3 passos de como funciona.
- **Participantes**: Formulário com **Nome** e **Sugestão de presente** e a grade de cards, cada um com o avatar (inicial do nome), o nome, a sugestão e o botão **Remover**. Ao adicionar, uma mensagem verde confirma a inclusão. Quando o back-end recusa o cadastro (nome vazio ou repetido), a mensagem de erro vinda do Spring Boot aparece em vermelho.
- **Sorteio**: Mostra se o sorteio já foi realizado (com data e hora) e o botão **Realizar sorteio / Refazer sorteio**. Depois do sorteio, o bloco **Quem eu tirei?** permite escolher o próprio nome e revelar o amigo secreto, exibido com o mesmo card dos participantes. O botão **Esconder e passar a vez** esconde o resultado para a próxima pessoa.
- **Back-end offline**: Se o Spring Boot não estiver rodando (ou o CORS não estiver configurado), o selo fica vermelho e as páginas mostram a mensagem de erro de conexão.

| <img src="prints/01_home.png" alt="Home" width="1000"/> |
|:----------------------------------------------------:|
|                        Home                          |

| <img src="prints/02_participantes.png" alt="Participantes" width="1000"/> |
|:----------------------------------------------------:|
|                    Participantes                     |

| <img src="prints/03_participante_adicionado.png" alt="Participante adicionado" width="1000"/> |
|:----------------------------------------------------:|
|               Participante adicionado                |

| <img src="prints/04_erro_nome_repetido.png" alt="Erro de nome repetido" width="1000"/> |
|:----------------------------------------------------:|
|         Erro vindo do Spring Boot (409)              |

| <img src="prints/05_sorteio_pendente.png" alt="Sorteio pendente" width="1000"/> |
|:----------------------------------------------------:|
|                  Sorteio pendente                    |

| <img src="prints/06_sorteio_realizado.png" alt="Sorteio realizado" width="1000"/> |
|:----------------------------------------------------:|
|                  Sorteio realizado                   |

| <img src="prints/07_revelacao.png" alt="Revelação" width="1000"/> |
|:----------------------------------------------------:|
|               Revelação do amigo secreto             |

| <img src="prints/08_backend_offline.png" alt="Back-end offline" width="1000"/> |
|:----------------------------------------------------:|
|                  Back-end offline                    |

---

## 📁 Estrutura do projeto

Os dois projetos ficam **lado a lado, dentro da mesma pasta**:

```
📁 AmigoSecreto
│
├── 📁 Back                                  ← Spring Boot (porta 8080)
│   ├── 📁 src/main
│   │   ├── ☕ java
│   │   │   └── 📦 com.example.back
│   │   │       │
│   │   │       ├── 🚀 application
│   │   │       │   └── BackApplication.java
│   │   │       │       └── Classe principal (scanBasePackages = "com.example.back")
│   │   │       │
│   │   │       ├── ⚙️ config
│   │   │       │   └── CorsConfig.java
│   │   │       │       └── Libera o front-end (http://localhost:5173) no CORS
│   │   │       │
│   │   │       ├── 🎮 controller
│   │   │       │   ├── AmigoSecretoController.java
│   │   │       │   │   └── Endpoints REST de participantes e do sorteio
│   │   │       │   └── StatusController.java
│   │   │       │       └── GET /api/status, usado pelo selo do Header
│   │   │       │
│   │   │       ├── 🚨 exception
│   │   │       │   ├── ErroResposta.java
│   │   │       │   │   └── Formato JSON padrão dos erros
│   │   │       │   ├── GlobalExceptionHandler.java
│   │   │       │   │   └── Converte as exceções em 400, 404, 405, 409 e 500
│   │   │       │   ├── DadosInvalidosException.java        (400)
│   │   │       │   ├── ParticipanteNaoEncontradoException.java (404)
│   │   │       │   └── RegraNegocioException.java          (409)
│   │   │       │
│   │   │       ├── 🧩 model
│   │   │       │   ├── Participante.java    └── { id, nome, sugestao }
│   │   │       │   ├── StatusSorteio.java   └── { realizado, totalParticipantes, minimoParticipantes, dataHora }
│   │   │       │   └── Revelacao.java       └── { participante, amigo }
│   │   │       │
│   │   │       └── 🧠 service
│   │   │           └── AmigoSecretoService.java
│   │   │               └── Guarda os dados em memória, valida, sorteia e revela
│   │   │
│   │   └── 📁 resources
│   │       └── application.properties
│   └── 📄 pom.xml
│
└── 📁 Front                                 ← React + Vite (porta 5173)
    ├── 📁 public
    │   ├── 🎅 papai-noel.jpg
    │   │   └── Foto do Papai Noel exibida na Home
    │   ├── 🎁 presente.svg
    │   │   └── Logo do cabeçalho
    │   └── 🔤 fonts
    │       └── Fontes Mountains of Christmas e Nunito (funcionam sem internet)
    │
    ├── 📁 src
    │   ├── ⚙️ config
    │   │   └── apiConfig.js
    │   │       └── Endereço do back-end (http://localhost:8080)
    │   │
    │   ├── 🔌 services
    │   │   ├── httpClient.js
    │   │   │   └── fetch centralizado + tratamento de erros (lê o campo "mensagem")
    │   │   ├── statusService.js
    │   │   │   └── Verifica se a API está online
    │   │   └── amigoSecretoService.js
    │   │       └── Funções que chamam os endpoints do AmigoSecretoController
    │   │
    │   ├── 🧩 components
    │   │   ├── Header.jsx
    │   │   │   └── Cabeçalho com logo, menu (NavLink) e selo de status da API
    │   │   └── ParticipanteCard.jsx
    │   │       └── Card de um participante (avatar, nome, sugestão e botão Remover)
    │   │
    │   ├── 📄 pages
    │   │   ├── Home.jsx
    │   │   │   └── Página inicial com o Papai Noel e os passos
    │   │   ├── Participantes.jsx
    │   │   │   └── Formulário de cadastro e grade de participantes
    │   │   └── Sorteio.jsx
    │   │       └── Realizar o sorteio e revelar o amigo secreto
    │   │
    │   ├── 🚀 App.jsx
    │   │   └── Componente raiz com o BrowserRouter, o Header e as rotas
    │   ├── 🎨 App.css
    │   │   └── Estilização das páginas, formulário, cards, mensagens e revelação
    │   ├── 🎨 index.css
    │   │   └── Estilos globais: fontes, cores, fundo com neve, botões, cabeçalho e Home
    │   └── main.jsx
    │       └── Ponto de entrada da aplicação (renderiza o App)
    │
    ├── 🌐 index.html
    ├── 📄 package.json
    │   └── Dependências e scripts do npm (inclusive dev:all)
    └── ⚡ vite.config.js
        └── Porta fixa 5173
```

---

## 📦 Dependências

### ☕ Back-end

Projeto criado em [start.spring.io](https://start.spring.io/) com **Maven**, Group `com.example`, Artifact `back` e a dependência **Spring Web**.

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webmvc</artifactId>
</dependency>
```

- **Spring Web** — controllers REST, conversão automática para JSON e servidor Tomcat embutido (`http://localhost:8080/`)
- **Sem banco de dados** — nada de JPA, MongoDB ou H2: tudo fica em listas Java dentro do `AmigoSecretoService`

### 🖥️ Front-end

```bash
npm create vite@latest Front -- --template react
cd Front
npm install
npm install react-router-dom
npm run dev
```

- **react / react-dom**: biblioteca de componentes e renderização no navegador
- **vite**: servidor de desenvolvimento e build (`http://localhost:5173/`)
- **react-router-dom**: rotas da aplicação (`BrowserRouter`, `Routes`, `Route`, `Link`, `NavLink`)
- **concurrently** (opcional): roda o back-end e o front-end no mesmo terminal (`npm run dev:all`)

---

## 🚀 Rodando os dois projetos ao mesmo tempo

| Servidor | Comando | Porta |
| --- | --- | --- |
| Back-end (Spring Boot) | `./mvnw spring-boot:run` (Windows: `.\mvnw.cmd spring-boot:run`) | 8080 |
| Front-end (Vite) | `npm run dev` | 5173 |

**Opção 1: dois terminais**

```bash
# Terminal 1
cd Back
./mvnw spring-boot:run

# Terminal 2
cd Front
npm install        # só na primeira vez
npm run dev
```

**Opção 2: um terminal só, com o `concurrently`** (já configurado no `package.json` do gabarito)

```bash
cd Front
npm install
npm run dev:all            # macOS / Linux
npm run dev:all:windows    # Windows
```

Abra [http://localhost:5173](http://localhost:5173). Quando o Spring Boot terminar de subir, o selo do cabeçalho muda sozinho para **API online**.

---

## 🎮 `AmigoSecretoController` (endpoints)

| Método | Endpoint | Chamada no service | Resposta |
|---|---|---|---|
| `GET` | `/api/participantes` | `listar()` | `200` lista de participantes |
| `POST` | `/api/participantes` | `adicionar(participante)` | `201` participante criado · `400` · `409` |
| `DELETE` | `/api/participantes/{id}` | `remover(id)` | `204` sem corpo · `404` |
| `GET` | `/api/sorteio` | `obterStatus()` | `200` situação do sorteio |
| `POST` | `/api/sorteio` | `sortear()` | `200` situação do sorteio · `409` |
| `GET` | `/api/sorteio/{id}` | `revelar(id)` | `200` `{ participante, amigo }` · `404` · `409` |

O `StatusController` (fornecido) responde em `GET /` e `GET /api/status` com `{ "api": "online", "aplicacao": "Amigo Secreto DIAW 2026" }`.

Exemplos de corpo:

```json
// POST /api/participantes  (enviado pelo front)
{ "nome": "Fernanda", "sugestao": "Livro de Spring Boot" }

// 201 Created  (devolvido pelo back)
{ "id": 7, "nome": "Fernanda", "sugestao": "Livro de Spring Boot" }

// 409 Conflict  (GlobalExceptionHandler)
{ "status": 409, "erro": "Conflict", "mensagem": "Já existe um participante chamado Diego.", "caminho": "/api/participantes", "timestamp": "2026-11-22T19:30:00" }
```

---

## 🧠 `AmigoSecretoService`

Responsável por guardar os dados em memória e aplicar as regras do amigo secreto. Ao subir a aplicação, a lista já começa com 6 participantes (João Paulo, Ana Clara, Bruno, Carla, Diego e Elisa).

| Função | O que faz |
|---|---|
| `listar()` | Devolve todos os participantes, na ordem de cadastro. |
| `buscarPorId(id)` | Devolve o participante ou lança `ParticipanteNaoEncontradoException` (404). |
| `adicionar(participante)` | Valida e inclui o participante, gerando o `id`. Nome obrigatório (até 40 caracteres) e único; sugestão opcional (até 60). Lança 400 ou 409. **Desfaz o sorteio.** |
| `remover(id)` | Remove o participante (404 se não existir). **Desfaz o sorteio.** |
| `sortear()` | Exige pelo menos 3 participantes (409). Embaralha a lista e cada pessoa tira a próxima da fila: ninguém tira a si mesmo e todos recebem presente. |
| `obterStatus()` | Devolve `StatusSorteio` com `realizado`, `totalParticipantes`, `minimoParticipantes` e `dataHora`. |
| `revelar(id)` | Devolve `Revelacao` com o participante e o amigo sorteado. Lança 404 (id inexistente) ou 409 (sorteio não realizado). |

---

## 🔐 CORS (`CorsConfig`)

O front roda em `http://localhost:5173` e a API em `http://localhost:8080`. **Porta diferente = origem diferente**, então sem o CORS o navegador bloqueia as requisições do React (erro de CORS no console e selo **API offline**).

```java
registry.addMapping("/**")
        .allowedOrigins("http://localhost:5173")
        .allowedMethods("GET", "POST", "DELETE", "OPTIONS")
        .allowedHeaders("*");
```

---

## 🔌 `amigoSecretoService.js`

Todas as funções são assíncronas (devolvem uma `Promise`). Em caso de erro, lançam um `Error` cujo `message` já traz o texto vindo do Spring Boot.

| Função | Método | Endpoint |
|---|---|---|
| `listarParticipantes()` | GET | `/api/participantes` |
| `adicionarParticipante({ nome, sugestao })` | POST | `/api/participantes` |
| `removerParticipante(id)` | DELETE | `/api/participantes/{id}` |
| `obterStatusSorteio()` | GET | `/api/sorteio` |
| `realizarSorteio()` | POST | `/api/sorteio` |
| `revelarAmigo(id)` | GET | `/api/sorteio/{id}` |

---

## 🧭 Rotas (`App.jsx`)

| Rota | Componente | Descrição |
|---|---|---|
| `/` | `Home` | Página inicial com o Papai Noel, o balão de boas-vindas e os passos. |
| `/participantes` | `Participantes` | Formulário de cadastro, mensagens de sucesso/erro e grade de cards com o botão **Remover**. |
| `/sorteio` | `Sorteio` | Situação do sorteio, botão **Realizar/Refazer sorteio** e o bloco **Quem eu tirei?**. |

---

## 🧩 `ParticipanteCard` (componente)

Recebe por **props** o objeto `participante` e, opcionalmente, a função `onRemover`. Exibe o avatar com a inicial do nome, o nome e a sugestão de presente (ou **“Sem sugestão, pode surpreender!”**). O botão **Remover** só aparece quando `onRemover` é passado. É o mesmo componente usado na grade de participantes e na revelação do amigo secreto (sem botão).

---

## 🔗 Documentação e links úteis

- [React: documentação oficial](https://react.dev/learn)
- [Vite: guia](https://vite.dev/guide/)
- [React Router: documentação](https://reactrouter.com/home)
- [Spring Boot: documentação](https://spring.io/projects/spring-boot)
- [Spring Initializr](https://start.spring.io/)
- [MDN: CORS](https://developer.mozilla.org/pt-BR/docs/Web/HTTP/CORS)
- [MDN: Fetch API](https://developer.mozilla.org/pt-BR/docs/Web/API/Fetch_API)

---

## 📄 Licença

Este projeto está licenciado sob a licença MIT — veja o arquivo [LICENSE](LICENSE) para mais detalhes.
