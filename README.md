# Cadastro de Clientes — Trabalho 2º Bimestre (MLP III)

## O que é o projeto
Aplicação web simples para **cadastrar, listar, alterar e excluir clientes**.
Feita para uma pequena empresa que precisa manter a lista de clientes organizada,
com validação do nome para evitar cadastros errados.

## A equipe
| Tema | Parte do artefato | Responsável |
|---|---|---|
| 1. Dados | Entidade e repositório com Spring Data JPA e MySQL | Klaiver |
| 2. Interface | Interface web com Spring MVC e Thymeleaf | Gabriel |
| 3. Padrões de projeto | Strategy nas regras de validação + camadas | Emerson e Pablo |
| 4. Teste unitário | Testes JUnit 5 e Mockito | Alexsander |

## Os quatro temas

### 1. Dados (JPA + MySQL)
- **Arquivos:** `Cliente.java`, `ClienteRepository.java`, `docker-compose.yml`, `application.properties`
- `Cliente` tem `@Entity`, `@Id`, `@GeneratedValue` e `@Column`: o Hibernate transforma a classe
  na tabela `cliente` (colunas `id` e `nome`) sozinho, por causa do `ddl-auto=update`.
- `ClienteRepository` estende `JpaRepository<Cliente, Integer>` e já ganha `save`, `findById`,
  `findAll` e `deleteById` sem escrever SQL.
- O MySQL roda no Docker (`docker-compose.yml`: banco `aula`, usuário `aluno`, senha `senha`).

### 2. Interface web (Spring MVC + Thymeleaf)
- **Arquivos:** `ClienteController.java`, `templates/clientes.html`, `static/css/estilo.css`
- O navegador acessa `/clientes` → o `ClienteController` recebe → chama o `ClienteService`
  → devolve a página `clientes.html` com a lista.
- `@GetMapping` lista; `@PostMapping` salva, altera e exclui.
- No HTML: `th:each` repete a linha por cliente, `th:text` mostra o valor, `th:action` monta a URL.
- Depois de cada ação usamos `redirect:/clientes` (padrão Post/Redirect/Get): F5 não salva de novo.
- A raiz do site (`/`) redireciona para `/clientes`.
- **CSS:** o visual da página fica em `src/main/resources/static/css/estilo.css`. Tudo que está na
  pasta `static` o Spring entrega direto ao navegador, sem passar pelo controller. O HTML liga o
  arquivo com `<link th:href="@{/css/estilo.css}">`. Assim o HTML cuida da estrutura e o CSS cuida
  da aparência (cores, cartão central, botões, tabela e a caixa vermelha das mensagens de erro).
  Também tem ajuste para tela de celular.

### 3. Padrões de projeto e boas práticas
- **Padrão aplicado:** Strategy.
- **Arquivos:** `RegraDeNome.java` (interface), `NomeObrigatorio.java`, `NomeMinimo.java`,
  `NomeSemNumeros.java` (as estratégias) e `ClienteService.java`.
- **Por quê:** cada regra de validação é uma classe pequena e independente. O serviço recebe a
  lista de todas as regras (o Spring injeta todo `@Component` que implementa `RegraDeNome`) e
  aplica uma por uma, sem saber quais são. Para criar uma regra nova basta criar uma classe nova;
  o serviço não muda. E as regras podem ser testadas sem subir servidor.
- **Boa prática — camadas:** Controller (tela) → Service (regras) → Repository (banco).
  O controller não chama mais o repositório.

  # Melhorias implementadas

## Strategy
- `RegraDeNome` continua sendo o contrato comum das estratégias.
- `NomeObrigatorio` agora trata `null` e texto vazio.
- `NomeMinimo` conta letras, não espaços ou símbolos.
- `NomeSemCaracteresInvalidos` permite letras acentuadas, espaços, hífen e apóstrofo; rejeita números e símbolos.
- `@Order` define a ordem de execução das estratégias injetadas pelo Spring.
- `NomeSemNumeros` foi removida porque sua função já está coberta por `NomeSemCaracteresInvalidos`.

## Camadas
- `ClienteService` normaliza espaços e centraliza a execução das estratégias.
- `buscarPorId` e `excluir` tratam clientes inexistentes com uma exceção própria.
- `GlobalExceptionHandler` centraliza a apresentação das mensagens de erro na tela.
- `ClienteController` ficou sem blocos `try/catch` repetidos.

## Testes
Foram atualizados os testes unitários das estratégias e do serviço. Eles cobrem nomes vazios, nomes curtos, acentos, hífens, apóstrofos, números, símbolos, normalização de espaços e clientes inexistentes.

### 4. Teste unitário (JUnit 5 + Mockito)
- **Arquivos** em `src/test/java/com/example/aula`:
  - `RegrasDeNomeTest` — testa cada regra com `new`, sem Spring e sem banco.
  - `ClienteServiceTest` — testa o serviço com repositório falso (`mock`), conferindo com
    `verify` se salvou ou não salvou.
  - `ClienteRepositoryTest` — testa o repositório no MySQL de verdade; `@Transactional` desfaz
    o que o teste gravou.
- **Como rodar:** `./mvnw test` (com o MySQL no ar) → `BUILD SUCCESS`.

## Tecnologias
Java 17 · Spring Boot · Spring Data JPA · MySQL 8 (Docker) · Spring MVC · Thymeleaf · HTML/CSS · JUnit 5 · Mockito · GitHub Codespaces

## Estrutura do projeto
```
aula/
├── docker-compose.yml
├── pom.xml
└── src/
    ├── main/java/com/example/aula/
    │   ├── AulaApplication.java
    │   ├── Cliente.java               (Dados)
    │   ├── ClienteRepository.java     (Dados)
    │   ├── ClienteController.java     (Interface)
    │   ├── ClienteService.java        (Padrões)
    │   ├── RegraDeNome.java           (Padrões)
    │   ├── NomeObrigatorio.java       (Padrões)
    │   ├── NomeMinimo.java            (Padrões)
    │   └── NomeSemNumeros.java        (Padrões)
    ├── main/resources/
    │   ├── application.properties     (Dados)
    │   ├── static/css/estilo.css      (Interface - visual)
    │   └── templates/clientes.html    (Interface)
    └── test/java/com/example/aula/
        ├── RegrasDeNomeTest.java      (Testes)
        ├── ClienteServiceTest.java    (Testes)
        └── ClienteRepositoryTest.java (Testes)
```

## Como foi realizado
- **Planejamento:** cada integrante ficou com um tema; o projeto inicial (Dados) foi criado primeiro
  e as outras partes foram construídas em cima dele.
- **Decisões:** mantivemos a entidade Cliente do guia para focar nos conceitos; tiramos o `required`
  do HTML para que a validação seja feita no servidor (serviço) e a mensagem de erro apareça na página.
- **Dificuldades:** _(preencher)_
- **Aprendizados:** _(preencher)_

## Como executar
```bash
cd aula
docker compose up -d        # sobe o MySQL (esperar ~20 s)
./mvnw test                 # roda os testes
./mvnw spring-boot:run      # sobe a aplicação
```
Abrir a aba **PORTS**, porta **8080**, e acrescentar `/clientes` no endereço.
