# Estudos em Kotlin: Backend, IA Generativa, Arquitetura e Android

Repositório dedicado aos meus estudos práticos e teóricos em **Kotlin**, abrangendo desenvolvimento backend com **Spring Boot**, integração com **Spring AI** e **Model Context Protocol (MCP)**, princípios de design de software (**SOLID** e **Arquitetura Hexagonal**), **testes unitários** e desenvolvimento mobile **Android** (com **XML**, **Jetpack Compose**, **Material Design** e padrões **MVVM**, **MVP** e **MVC**).

---

## Sumário

- [Tópicos de Estudo](#tópicos-de-estudo)
- [Checklist Detalhado de Estudos](#Checklist-Detalhado-de-Estudos)
- [Próximos Passos e Evolução](#próximos-passos-e-evolução)

---

## Tópicos de Estudo

### 1. Backend & IA com Kotlin
- **Kotlin + Spring Boot:** Criação de APIs REST, injeção de dependências, validação de dados, tratamento global de exceções, configurações com Kotlin e integração com banco de dados.
- **Kotlin + Spring AI:** Integração com modelos de linguagem (LLMs), prompts, embeddings, RAG (*Retrieval-Augmented Generation*) e estruturação de respostas com Kotlin.
- **MCP (*Model Context Protocol*):** Exposição de ferramentas (*tools*), recursos (*resources*) e contextos padronizados para conectar aplicações e agentes de IA a fontes de dados e serviços externos.

### 2. Arquitetura, Design e Qualidade de Código
- **Arquitetura Hexagonal (*Ports and Adapters*):** Isolamento das regras de negócio no domínio, separando portas de entrada/saída de detalhes de infraestrutura (frameworks, bancos de dados, APIs externas e clientes de IA).
- **Kotlin e SOLID:** Aplicação de *Single Responsibility*, *Open/Closed*, *Liskov Substitution*, *Interface Segregation* e *Dependency Inversion* usando recursos idiomáticos do Kotlin (interfaces, *sealed classes/interfaces*, *data classes*, funções de extensão e delegação).
- **Testes Unitários:** Escrita de testes isolados, rápidos e confiáveis para regras de negócio, casos de uso, ViewModels/Presenters e adaptadores, utilizando ferramentas como JUnit, MockK / Mockito e coroutines test.

### 3. Desenvolvimento Android
- **UI com XML & Jetpack Compose:** Construção de interfaces declarativas modernas com Jetpack Compose e manutenção/compreensão de layouts tradicionais baseados em XML.
- **Material Design:** Aplicação de temas, tipografia, cores dinâmicas, componentes e padrões de acessibilidade e usabilidade do Material Design.
- **Padrões Arquiteturais Mobile:** Comparação prática e implementação de **MVVM** (*Model-View-ViewModel*), **MVP** (*Model-View-Presenter*) e **MVC** (*Model-View-Controller*), analisando separação de responsabilidades, estado de UI e testabilidade.

---
## Checklist Detalhado de Estudos

# Estudos em Kotlin: Spring Boot do ZERO ao Avançado

Repositório dedicado aos meus estudos práticos no curso **Kotlin e Spring do ZERO ao Avançado** (106 aulas). Estou registrando meu progresso, aplicando os conceitos aprendidos e versionando o código desenvolvido em cada etapa.

---

## Sumário

- [Progresso Atual do Curso](#progresso-atual-do-curso)
- [Checklist Detalhado (Aulas 4 a 106)](#checklist-detalhado-aulas-4-a-106)
- [Estrutura do Repositório](#estrutura-do-repositório)
- [Como Executar](#como-executar)

---

## Progresso Atual do Curso

- **Total de Aulas:** 106
- **Aulas Concluídas:** 19
- **Andamento:** `19 de 106` concluídos
- **Ponto atual:** Aula `20. Collections`

### Blocos de Estudo do Currículo:

1.  **Fundamentos de Kotlin (Aulas 4–21):** Instalação de ambiente (JVM, IntelliJ, Postman), estrutura do projeto, sintaxe básica (classes, objetos, construtores, atributos, funções, variáveis, tipos), controle de fluxo (if/else, when, loops), Null Safety e Collections.
2.  **Desenvolvimento de API REST (Aulas 22–39):** Criação de controllers, primeiros endpoints, verbos HTTP, padrões REST, manipulação de `Customer` (Data Class, GET, POST, PUT, DELETE), status de retorno, Path Params, Query Params, Collections do Postman e introdução à camada Service.
3.  **Persistência com MySQL e Spring Data (Aulas 40–55):** Instalação MySQL, conceitos SQL, configuração do banco no projeto, Spring Data Repository, transformação de Model em Entity, Flyway Migrations (Customer e Book), operações CRUD de Book, relacionamentos, bloqueios de negócio e paginação.
4.  **Tratamento de Erros e Validações (Aulas 56–74):** Padrões de retorno de erro, Controller Advice, exceptions customizadas, Bean Validation, custom validator, Beans e Configurations, Swagger/OpenAPI e implementação de fluxo de Purchase (Eventos e Listeners assíncronos).
5.  **Segurança e JWT (Aulas 75–89):** Introdução ao Spring Security, criptografia de senha, configuração de segurança, filtros de autenticação e autorização, geração e validação de JWT, rotas de Admin, segurança por usuário e CORS.
6.  **Refinamentos e Testes (Aulas 90–106):** Ajustes de segurança e CORS, melhorias na paginação, Spring Profiles, introdução a testes unitários (JUnit, MockK), cobertura de testes com Jacoco, testes de erros, testes de Service, testes de Repository e testes integrados de Controller.

---

## Checklist Detalhado (Aulas 4 a 106)

*Nota: Os itens marcados com **[x]** correspondem às aulas 4 a 19.*

### 1. Fundamentos de Kotlin
- [x] **4.** Instalando JVM
- [x] **5.** Instalando IntelliJ
- [x] **6.** Instalando Postman
- [x] **7.** Criando nosso projeto com Spring Initializer
- [x] **8.** Entendendo estrutura de arquivos do projeto
- [x] **9.** Classes, Objetos e Construtores
- [x] **10.** Atributos e acessos
- [x] **11.** Funções, Retornos e Parametros
- [x] **12.** Variaveis
- [x] **13.** Tipos básicos do Kotlin
- [x] **14.** Estrutura de Decisão - If/Else
- [x] **15.** Multiplos retornos da função
- [x] **16.** Estruturas de Repetição
- [x] **17.** Estrutura de Decisão - When
- [x] **18.** Null Safety
- [x] **19.** Null Safety - Parte 2
- [ ] **20.** Collections *(Em andamento)*
- [ ] **21.** Companion Object

### 2. Construindo API REST
- [ ] **22.** O que são controladores?
- [ ] **23.** Criando nosso primeiro endpoint
- [ ] **24.** Alterando o Path do nosso endpoint
- [ ] **25.** Diferentes verbos HTTP e Para que serve cada um deles
- [ ] **26.** Um pouco sobre REST
- [ ] **27.** Retornando um Customer no GET
- [ ] **28.** O que é um Data Class?
- [ ] **29.** Implementando o Post Customer
- [ ] **30.** Alterando o Status de Retorno
- [ ] **31.** Refatorando um pouco
- [ ] **32.** Recebendo um Path Param
- [ ] **33.** Implementando PUT
- [ ] **34.** Implementando DELETE
- [ ] **35.** Adicionando query params
- [ ] **36.** Criando Collections do Postman
- [ ] **37.** Pra que serve a camada Service?
- [ ] **38.** Adicionando a camada nos endpoints criados
- [ ] **39.** O que ainda podemos melhorar?

### 3. Banco de Dados e Persistência
- [ ] **40.** Instalando o MySql
- [ ] **41.** Conceitos básicos de SQL
- [ ] **42.** Camada Repository e Spring Data
- [ ] **43.** Configurando o Banco de Dados no Projeto
- [ ] **44.** Transformando o Customer Model em uma Entity
- [ ] **45.** Implementando o nosso Repository
- [ ] **46.** Utilizando FlyWay
- [ ] **47.** Criando Migration de Books
- [ ] **48.** Criando Model de Book
- [ ] **49.** Criando Post Book e Salvando no banco
- [ ] **50.** Criando outros metodos do Book
- [ ] **51.** Deletando livros ao deletar Customer
- [ ] **52.** Adicionando Status no Customer e ajustando deleções
- [ ] **53.** Bloqueando alteração de status de livros cancelados/deletados
- [ ] **54.** Alterando o retorno de BookModel e Customer Model
- [ ] **55.** Adicionando Paginação em Livro

### 4. Validações e Fluxos de Negócio
- [ ] **56.** Como devemos retornar os erros?
- [ ] **57.** Criando o Controller Advice
- [ ] **58.** Criando e tratando nossas próprias exceptions
- [ ] **59.** Centralizando nossas mensagens de erro
- [ ] **60.** Criando a Bad Request Exception
- [ ] **61.** Validações na Requisição com Spring Validator
- [ ] **62.** Tratando a exception lançada
- [ ] **63.** Adicionando validaçoes em outros endpoints
- [ ] **64.** Criando uma Custom Validation
- [ ] **65.** O que são Beans e Configurations?
- [ ] **66.** Configurando o Swagger
- [ ] **67.** O que são eventos?
- [ ] **68.** Modelando e criando o Endpoint Purchase (Compra)
- [ ] **69.** Criando Migration de Purchase (Compra)
- [ ] **70.** Desenvolvendo o Purchase Mapper
- [ ] **71.** Disparando nosso primeiro Evento
- [ ] **72.** Criando os Listeners do Evento
- [ ] **73.** Deixando nossos Eventos Assincronos
- [ ] **74.** Desafio de Implementação

### 5. Segurança com Spring Security e JWT
- [ ] **75.** O que é Spring Security?
- [ ] **76.** Adicionando Senha no Customer
- [ ] **77.** Criando tabela de Roles
- [ ] **78.** Adicionando dependência do Spring Security e Criptografando Senha
- [ ] **79.** Iniciando configuração de Segurança
- [ ] **80.** Implementar o filter de Autenticação
- [ ] **81.** Realizando a Autenticação
- [ ] **82.** Criando o JWT Token
- [ ] **83.** Implementar o filter de Autorização
- [ ] **84.** Implementando rota de Admin
- [ ] **85.** Permitir que o Usuário acesse apenas seu próprio recurso
- [ ] **86.** Configuração de Cors e liberar swagger
- [ ] **87.** Tratar Exception e Melhorar retorno
- [ ] **88.** Automatizando o Postman
- [ ] **89.** Padronizando Rotas com REST e tornando imports Private

### 6. Refinamentos e Testes
- [ ] **90.** Ajustando o Spring Security
- [ ] **91.** Ajuste Configuração de CORS
- [ ] **92.** Melhorando a Paginação
- [ ] **93.** Spring Profiles
- [ ] **94.** O que são testes unitários?
- [ ] **95.** Criando nosso primeiro teste com Junit e Mockk
- [ ] **96.** Entendendo mais sobre os métodos utilizados
- [ ] **97.** Finalizando os testes do GetAll
- [ ] **98.** Utilizando o Jacoco para reports de Coverage
- [ ] **99.** Testes de Erros
- [ ] **100.** Finalizando os testes do Customer Service
- [ ] **101.** Utilizando Slot
- [ ] **102.** Utilizando o MockK Static
- [ ] **103.** Testando um Repository
- [ ] **104.** Testes Integrados - Testando o Customer Controller - Parte 1
- [ ] **105.** Testes Integrados - Testando o Customer Controller - Parte 2
- [ ] **106.** Testes Integrados - Testando o Customer Controller - Parte 3

---


## Kotlin + Spring Boot
- [ ] Criar endpoints REST (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`) e status HTTP adequados
- [ ] Trabalhar com `data classes`, *nullable types*, *extension functions* e `sealed classes` nas APIs
- [ ] Configurar injeção de dependências, *beans* e perfis (`dev`, `test`, `prod`)
- [ ] Aplicar validação de entrada e tratamento global de exceções (`@ControllerAdvice`)
- [ ] Integrar banco de dados (Spring Data JPA / JDBC) e *migrations* (Flyway ou Liquibase)
- [ ] Trabalhar com segurança/autenticação e observabilidade (*actuator*, *logs* e métricas)

### Kotlin + Spring AI
- [ ] Configurar `ChatClient` / `ChatModel` e conectar com provedores de LLM
- [ ] Criar e versionar *prompts* dinâmicos (*system* e *user messages*, *templates*)
- [ ] Mapear respostas estruturadas para `data classes` do Kotlin (*Structured Output*)
- [ ] Implementar *embeddings*, ingestão de documentos e busca semântica (*RAG*)
- [ ] Registrar e testar ferramentas (*Tool Calling* / *Function Calling*) invocadas pelo modelo

### MCP (*Model Context Protocol*)
- [ ] Entender a arquitetura do MCP (*Host*, *Client*, *Server* e transportes)
- [ ] Implementar *Tools* (ações executáveis com parâmetros tipados e validação)
- [ ] Expor *Resources* (dados e contextos legíveis por URI) e *Prompts* reutilizáveis
- [ ] Conectar um servidor MCP a um cliente/agente e validar fluxos ponta a ponta

### Arquitetura Hexagonal
- [ ] Separar claramente Domínio/Aplicação das camadas de Infraestrutura (*frameworks*, banco, APIs)
- [ ] Definir Portas de Entrada (*Primary/Driving Ports* — casos de uso) e interfaces de domínio
- [ ] Definir Portas de Saída (*Secondary/Driven Ports* — repositórios, *gateways*, clientes de IA/MCP)
- [ ] Implementar *Adapters* de entrada (controllers, consumidores, UI) e de saída
- [ ] Garantir que o núcleo de negócio não dependa de anotações ou classes de *framework*

### Kotlin e SOLID
- [ ] **SRP** (*Single Responsibility*): dividir classes/funções grandes com coesão clara
- [ ] **OCP** (*Open/Closed*): estender comportamentos via interfaces, *sealed hierarchies* e estratégias
- [ ] **LSP** (*Liskov Substitution*): evitar heranças que quebrem contratos ou lancem exceções inesperadas
- [ ] **ISP** (*Interface Segregation*): criar interfaces pequenas e específicas por papel
- [ ] **DIP** (*Dependency Inversion*): depender de abstrações no domínio e injetar implementações

### Testes Unitários
- [ ] Estruturar testes seguindo padrões claros (*AAA*: *Arrange, Act, Assert* / *Given-When-Then*)
- [ ] Cobrir caminhos felizes, regras de negócio, validações e casos de borda/erro
- [ ] Usar *mocks*, *fakes*, *stubs* e *spies* com parcimônia para isolar a unidade sob teste
- [ ] Testar código assíncrono / *coroutines* e fluxos reativos (`StateFlow` / `Flow`)

### Android: XML, Jetpack Compose e Material Design
- [ ] Criar telas em **Jetpack Compose** (*Composables*, *State hoisting*, listas, navegação)
- [ ] Manter e criar layouts em **XML** (*ConstraintLayout*, *RecyclerView*, *ViewBinding*, *Activities/Fragments*)
- [ ] Aplicar **Material Design** (tema/cores, tipografia, componentes, modo escuro)
- [ ] Cuidar do ciclo de vida, recomposição/otimização de UI e acessibilidade

### Arquiteturas Mobile: MVVM, MVP e MVC
- [ ] **MVVM**: expor estado reativo (`StateFlow`/`LiveData`) no `ViewModel` e observar na `View`
- [ ] **MVP**: delegar lógica de apresentação ao `Presenter` via contrato/interface com a `View`
- [ ] **MVC**: identificar papéis de `Model`, `View` e `Controller` e o acoplamento comum no Android
- [ ] Comparar *trade-offs* de testabilidade, ciclo de vida e manutenção entre os três padrões
