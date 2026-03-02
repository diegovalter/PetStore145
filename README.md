# 🐾 Automação de API - Swagger PetStore (Rest-Assured)

Este projeto realiza a automação completa dos endpoints da **PetStore**, utilizando o ecossistema Java moderno. A solução cobre desde validações simples de contrato até testes parametrizados em massa, utilizando integração com JSON e CSV para gestão de massa de dados.

---

## 📋 Funcionalidades Automatizadas

### 🐕 Ciclo de Vida do Pet (CRUD)

* **POST:** Inclusão de novos animais utilizando arquivos JSON externos.
* **GET:** Consulta de dados validando objetos complexos (Categorias e Tags).
* **PUT:** Atualização de status (ex: de `available` para `sold`) com validação de retorno.
* **DELETE:** Remoção de registros e validação da mensagem de confirmação.

### 📊 Data-Driven Testing (DDT)

* **Massa em CSV:** Utiliza o arquivo `pets.csv` para executar o mesmo cenário de criação múltiplas vezes com diferentes entradas (Scooby, Bichento, Nemo).
* **Conversão de Objetos (GSON):** Transforma a massa bruta do CSV em objetos Java (POJO) e, em seguida, em JSON para envio à API.

### 🔐 Segurança e Integração

* **User Login:** A classe `TestUser` realiza a autenticação e extrai dinamicamente o **Token/API Key** da mensagem de resposta para ser utilizado nos headers das demais requisições.

---

## 🛠️ Tecnologias Utilizadas

* **Java 25** — Versão mais recente para suporte a recursos modernos.
* **Rest-Assured 5.5.6** — Framework para testes de serviços REST.
* **JUnit 6** — Orquestração de testes e ordenação de execução (`@Order`).
* **GSON** — Serialização e desserialização de objetos JSON.
* **Maven** — Gerenciamento de dependências (`pom.xml`).

---

## 🏗️ Estrutura do Projeto

```text
├── src/
│   ├── main/java/petstore/
│   │   └── Pet.java             # Classe de Modelo (POJO) com subclasses internas
│   ├── test/java/petstore/
│   │   ├── TestPet.java         # Testes de integração do endpoint /pet
│   │   └── TestUser.java        # Autenticação e extração de Token
│   └── test/resources/
│       ├── data/                # Payloads estáticos (pet.json, petput.json)
│       └── pets.csv             # Massa de dados para testes parametrizados
├── pom.xml                      # Configuração do projeto e dependências
└── README.md                    # Documentação

```

---

## 🚀 Como Executar o Projeto

1. **Instale as dependências via Maven:**
```bash
mvn clean install

```


2. **Execute os testes:**
Os testes seguem uma ordem lógica definida (`@TestMethodOrder`).
```bash
mvn test

```



---

## 💡 Diferenciais Técnicos

* **Ordenação de Métodos:** Uso de `@Order` para garantir que o animal seja criado antes de ser consultado ou deletado.
* **Extração de Texto:** No método de login, utiliza-se `substring` para isolar o token dinâmico retornado na mensagem de sucesso.
* **Flexibilidade:** A função `lerJson()` permite que a manutenção dos payloads seja feita fora das classes Java, facilitando ajustes rápidos na massa de teste.
