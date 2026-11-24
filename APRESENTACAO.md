# Roteiro da Apresentação (~5 min por integrante)

**Ordem:** Dados → Interface → Padrões de projeto → Teste unitário
(cada parte se apoia na anterior, então a história fica contínua).

**Antes de começar (quem opera o artefato):**
```bash
cd aula
docker compose up -d
./mvnw spring-boot:run
```
Aba PORTS → porta 8080 → `/clientes`.

---

## 1. Dados (Spring Data JPA + MySQL)

**Mostrar:** `docker-compose.yml`, `application.properties`, `Cliente.java`, `ClienteRepository.java`

**Falar:**
1. "O MySQL roda dentro do Docker. O `docker-compose.yml` cria o banco `aula` com usuário `aluno`."
2. "O `application.properties` diz ao Spring onde está o banco. O `ddl-auto=update` faz o Hibernate
   criar a tabela sozinho e o `show-sql=true` mostra o SQL no terminal."
3. "A classe `Cliente` é uma **entidade**: `@Entity` vira tabela, `@Id` é a chave primária,
   `@GeneratedValue` é o auto incremento e `@Column(nullable=false)` é NOT NULL."
4. "O `ClienteRepository` é só uma interface que estende `JpaRepository`. Sem escrever nada,
   já temos `save`, `findAll`, `findById` e `deleteById`."

**Demonstrar:**
```bash
docker compose exec mysql mysql -ualuno -psenha aula -e "describe cliente;"
```
→ mostra as colunas `id` e `nome`, criadas pelo Hibernate.

---

## 2. Interface (Spring MVC + Thymeleaf)

**Mostrar:** `ClienteController.java`, `templates/clientes.html`, `static/css/estilo.css`

**Falar:**
1. "O fluxo é: navegador → **Controller** → serviço → banco → volta a página HTML."
2. "`@GetMapping("/clientes")` lista: coloca os clientes no `Model` e devolve `"clientes"`,
   que é o nome do arquivo `clientes.html`."
3. "`@PostMapping` salva, altera e exclui. `@RequestParam` pega o campo `nome` do formulário
   e `@PathVariable` pega o `{id}` da URL."
4. "No HTML, `th:each` repete a linha para cada cliente, `th:text` mostra o valor e
   `th:action` monta o endereço do formulário."
5. "Depois de salvar usamos `redirect:` (Post/Redirect/Get): se apertar F5, não salva de novo."
6. "O visual fica no `estilo.css`, dentro da pasta `static`. O Spring entrega o que está em
   `static` direto ao navegador, e o HTML liga o arquivo com `th:href="@{/css/estilo.css}"`.
   Separamos estrutura (HTML) de aparência (CSS)."

**Demonstrar:** salvar **Ana** e **Carlos** → alterar Ana para **Ana Paula** → excluir **Carlos**
→ apertar F5 → mostrar o SQL (insert, update, delete) aparecendo no terminal.

---

## 3. Padrões de projeto (Strategy + camadas)

**Mostrar:** `RegraDeNome.java`, `NomeObrigatorio.java`, `NomeMinimo.java`, `NomeSemNumeros.java`,
`ClienteService.java`

**Falar:**
1. "**Problema:** a regra 'nome obrigatório' estava só no HTML (`required`). Isso vale só no
   navegador e não dá para testar sem subir o servidor."
2. "**Solução — padrão Strategy:** cada regra é uma classe que implementa a mesma interface
   `RegraDeNome`, com o método `validar`."
3. "O `ClienteService` recebe uma `List<RegraDeNome>` — o Spring injeta todas as classes
   `@Component` que implementam a interface — e aplica todas com `forEach`, sem saber quais são."
4. "**Vantagem:** para criar uma regra nova, é só criar uma classe nova. O serviço não muda."
5. "**Boa prática — camadas:** Controller cuida da tela, Service cuida das regras,
   Repository cuida do banco. O controller não fala mais com o repositório."

**Demonstrar:** salvar em branco → "Informe o nome do cliente." · salvar **Al** → "pelo menos 3
letras" · salvar **Ana2** → "não pode ter números".

---

## 4. Teste unitário (JUnit 5 + Mockito)

**Mostrar:** `RegrasDeNomeTest.java`, `ClienteServiceTest.java`, `ClienteRepositoryTest.java`

**Falar:**
1. "Temos três níveis de teste, do mais simples ao que usa o banco."
2. "`RegrasDeNomeTest`: cria cada regra com `new` e testa. `assertThrows` confere que rejeita
   o nome errado e `assertDoesNotThrow` que aceita o certo. Não precisa de Spring nem banco —
   isso só foi possível por causa do padrão Strategy."
3. "`ClienteServiceTest`: usa o **Mockito** para criar um repositório de mentira (`mock`).
   Com `verify` conferimos se o serviço chamou o `save` — e que **não** chamou quando o nome
   é inválido. O `ArgumentCaptor` confere que os espaços foram removidos."
4. "`ClienteRepositoryTest`: usa o MySQL de verdade (`@SpringBootTest`). O `@Transactional`
   desfaz tudo no final, para não sujar a tabela."

**Demonstrar:**
```bash
./mvnw test
```
→ `BUILD SUCCESS` (ou painel Testing do VS Code, ícone de frasco).
