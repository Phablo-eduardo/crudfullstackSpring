# O que está sendo feito nesta branch (feature/pessoa-entity-curso-entity)?

### Objetivo
Implementar as entidades principais do domínio acadêmico: Pessoa e Curso, com suas respectivas camadas (Model, Repository, Service, Controller) e endpoints REST completos, utilizando JPA/Hibernate e banco relacional (H2).

---

### Principais mudanças
- Criação da entidade Pessoa (id, nome, idade, email, ativo).
- Criação da entidade Curso (id, nome, cargaHoraria, ativo).
- Implementação dos repositórios JPA para ambas as entidades.
- Implementação dos serviços de CRUD para Pessoa e Curso.
- Implementação dos controllers REST para Pessoa e Curso.
- Configuração do banco H2 e JPA no application.properties.

---

### Diagrama Conceitual (Entidades)
```mermaid
erDiagram
    PESSOA {
        Long id PK
        String nome
        int idade
        String email
        boolean ativo
    }
    CURSO {
        Long id PK
        String nome
        int cargaHoraria
        boolean ativo
    }
```

---

### Fluxo de execução
1. O usuário faz uma requisição HTTP para `/api/pessoas` ou `/api/curso`.
2. O Controller recebe a requisição e chama o Service correspondente.
3. O Service utiliza o Repository (JPA) para acessar o banco relacional H2.
4. O resultado é retornado ao usuário em formato JSON.

---

### Vantagens da abordagem
- Estrutura inicial sólida para o domínio acadêmico.
- Facilita a expansão para novas entidades e relacionamentos.
- Uso de JPA/Hibernate permite fácil migração para outros bancos relacionais.
- Endpoints REST padronizados e prontos para integração com frontend.

---

> Para exemplos de uso, consulte os endpoints REST de Pessoa e Curso.
# Backend Spring Boot

CRUD com MongoDB Atlas


## Atividade Prática

Consulte o enunciado e veja o diagrama das entidades abaixo para realizar a atividade proposta:

### Enunciado

Você está desenvolvendo uma aplicação de cadastro acadêmico utilizando Java, Spring Boot e JPA. O objetivo é praticar a criação de APIs REST completas, com operações básicas de cadastro (CRUD) para diferentes entidades do domínio escolar.

#### O que você deve fazer:

1. **Estude o exemplo das entidades `Curso` e `Pessoa` já implementadas no projeto.**
   - Analise como estão organizados os arquivos Model, Repository, Service, Controller e DataLoader.
   - Observe como cada camada se comunica e como as operações básicas (listar, criar, atualizar, excluir) são implementadas.

2. **Crie mais 5 entidades seguindo exatamente o mesmo padrão:**
   - Professor
   - Disciplina
   - Turma
   - Matricula
   - Avaliacao

   Para cada entidade, implemente:
   - Model (com atributos e anotações JPA)
   - Repository (interface estendendo JpaRepository)
   - Service (lógica de negócio, CRUD)
   - Controller (endpoints REST)
   - DataLoader (popular dados fake para testes)

3. **Teste todos os endpoints utilizando o Postman ou outra ferramenta de sua preferência.**
   - Garanta que é possível criar, listar, atualizar e excluir registros de cada entidade.

4. **Documente no final do arquivo quais endpoints você criou e exemplos de uso.**

#### Dicas:
- Use nomes e tipos de atributos coerentes com o contexto de cada entidade.
- Siga o padrão de organização do projeto para facilitar a manutenção e entendimento do código.
- Não implemente pesquisa e paginação nesta branch (isso será feito em outra etapa).

---


### Diagrama das Entidades

> **Atenção:** O diagrama abaixo utiliza sintaxe Mermaid. O GitHub pode não renderizar automaticamente para todos os usuários ou tipos de diagrama. Caso não visualize o diagrama, copie o bloco abaixo e cole no [Mermaid Live Editor](https://mermaid.live/) para visualização gráfica.

```mermaid
  erDiagram
    TURMA {
        Long id
        String nome
        int ano
        boolean ativo
    }
    MATRICULA {
        Long id
        Long pessoaId
        Long cursoId
        String dataMatricula
        boolean ativo
    }
    AVALIACAO {
        Long id
        Long pessoaId
        Long disciplinaId
        double nota
        String data
        boolean ativo
    }
    PESSOA {
        Long id
        String nome
        int ano
    }
    DISCIPLINA {
        Long id
    }

        PESSOA ||--o{ MATRICULA : faz
    CURSO ||--o{ MATRICULA : possui
    PESSOA ||--o{ AVALIACAO : recebe
    DISCIPLINA ||--o{ AVALIACAO : compoe
    TURMA ||--o{ PESSOA : agrupa
    PROFESSOR ||--o{ DISCIPLINA : ministra
    
        CURSO {
            Long id
            String nome
            boolean ativo
        }
        PROFESSOR {
            Long id
            String nome
            String area
            boolean ativo
        }