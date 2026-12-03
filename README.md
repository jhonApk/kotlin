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

### Kotlin + Spring Boot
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
