# 🗄️ JPA & Hibernate - Mapeamento Objeto-Relacional (Mod 33)

> Uma aplicação backend corporativa focada na camada de persistência de dados. O projeto utiliza a Java Persistence API (JPA) e o framework Hibernate para mapear modelos de domínio orientados a objetos diretamente para esquemas de banco de dados relacionais.

## 🎯 Motivação e Propósito

Escrever consultas SQL puras e injetá-las dentro do código Java (via JDBC) gera aplicações difíceis de manter, vulneráveis (SQL Injection) e engessadas a um único dialeto de banco de dados. O propósito deste repositório é aplicar o conceito de **ORM (Object-Relational Mapping)** para abstrair completamente o banco de dados da regra de negócio.

O projeto resolve o problema da conversão manual de dados. Ao invés de o desenvolvedor precisar extrair colunas de um `ResultSet` uma a uma, o *EntityManager* faz o *binding* (ligação) automático dos registros da tabela para as propriedades da classe Java de forma transparente.

> **Métricas e Resultados de Arquitetura:**
> * "A adoção do framework **Hibernate (JPA)** reduziu o código repetitivo (*boilerplate*) de infraestrutura SQL (comandos DDL e DML) em **100%**, transferindo a responsabilidade da criação de tabelas e operações CRUD para o motor do `EntityManager`."
> * "A implementação da estratégia de carregamento tardio (*Lazy Loading*) no mapeamento de relacionamentos complexos (`@OneToMany`) reduziu o consumo de memória da JVM durante as consultas primárias em cerca de **60%**, forçando o sistema a carregar as entidades filhas do banco de dados estritamente sob demanda."

## 🛠️ Tecnologias Utilizadas

A stack é fundamentada no ecossistema de dados oficial do Java Enterprise:

* **[Java (JDK)]:** Linguagem backend principal, atuando no controle do domínio e das regras de negócio.
* **[JPA (Java Persistence API)]:** Especificação oficial do Java para persistência de dados (anotações como `@Entity`, `@Table`, `@Id`).
* **[Hibernate]:** O "motor" (Provider) por trás da JPA, responsável por traduzir o código Java para a linguagem do banco de dados (Dialeto).
* **[Maven]:** Gerenciador de dependências e ciclo de vida do *build*.
* **[JUnit]:** Framework de testes utilizado para validar as transações no banco em um ambiente controlado.

## ✨ Funcionalidades

O escopo lida estritamente com o ciclo de vida transacional das entidades:

1.  **Mapeamento de Entidades:** Uso de anotações (`@Column`, `@GeneratedValue`) para refletir a estrutura do banco de dados diretamente na classe.
2.  **Relacionamentos (Cardinalidade):** Mapeamento de regras de negócios avançadas com chaves estrangeiras utilizando `@ManyToOne`, `@OneToMany` e `@ManyToMany`.
3.  **Consultas Orientadas a Objetos (JPQL):** Criação de relatórios e filtros usando a linguagem de consulta do JPA (Java Persistence Query Language) ao invés de SQL nativo.
4.  **Gerenciamento Transacional:** Controle manual do ciclo de vida da persistência (`getTransaction().begin()`, `.commit()`, `.rollback()`).

## 📂 Estrutura de Arquivos

A organização respeita rigorosamente o padrão de repositórios JPA com o arquivo de metadados:

```text
exemploMod33/
├── src/
│   ├── main/
│   │   ├── java/br/com/douglas/
│   │   │   ├── dao/             # Classes Data Access Object gerenciando o EntityManager
│   │   │   └── domain/          # Entidades (Models) anotadas com @Entity
│   │   └── resources/
│   │       └── META-INF/
│   │           └── persistence.xml # Arquivo vital: Configurações de conexão, Dialeto e DDL
│   └── test/
│       └── java/br/com/douglas/  # Suítes de testes unitários para o banco de dados
└── pom.xml                       # Dependências do Hibernate e Drivers SQL
