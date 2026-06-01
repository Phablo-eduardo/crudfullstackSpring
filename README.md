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

        ---

# Entidades Implementadas

Além das entidades já existentes (`Pessoa` e `Curso`), foram implementadas as seguintes entidades:

* Professor
* Disciplina
* Turma
* Matricula
* Avaliacao

Cada entidade possui:

* Model
* Repository
* Service
* Controller
* DataLoader

seguindo o mesmo padrão arquitetural utilizado no projeto.

---

# Endpoints Disponíveis

## Pessoa

### Listar pessoas

GET /api/pessoas

### Criar pessoa

POST /api/pessoas

Exemplo:

```json
{
  "nome": "João Silva",
  "idade": 25,
  "email": "joao@email.com",
  "ativo": true
}
```

### Atualizar pessoa

PUT /api/pessoas/{id}

### Excluir pessoa

DELETE /api/pessoas/{id}

---

## Curso

### Listar cursos

GET /api/cursos

### Criar curso

POST /api/cursos

Exemplo:

```json
{
  "nome": "Análise e Desenvolvimento de Sistemas",
  "cargaHoraria": 2400,
  "ativo": true
}
```

### Atualizar curso

PUT /api/cursos/{id}

### Excluir curso

DELETE /api/cursos/{id}

---

## Professor

GET /professores

POST /professores

PUT /professores/{id}

DELETE /professores/{id}

Exemplo:

```json
{
  "nome": "Carlos Souza",
  "idade": 45,
  "email": "carlos@email.com",
  "area": "Banco de Dados",
  "ativo": true
}
```

---

## Disciplina

GET /disciplinas

POST /disciplinas

PUT /disciplinas/{id}

DELETE /disciplinas/{id}

Exemplo:

```json
{
  "nome": "Programação Java",
  "cargaHoraria": 80,
  "ativo": true
}
```

---

## Turma

GET /turmas

POST /turmas

PUT /turmas/{id}

DELETE /turmas/{id}

Exemplo:

```json
{
  "nome": "ADS 2026",
  "ano": 2026,
  "ativo": true
}
```

---

## Matricula

GET /matriculas

POST /matriculas

PUT /matriculas/{id}

DELETE /matriculas/{id}

Exemplo:

```json
{
  "pessoaId": 1,
  "cursoId": 1,
  "dataMatricula": "2026-05-31",
  "ativo": true
}
```

---

## Avaliacao

GET /avaliacoes

POST /avaliacoes

PUT /avaliacoes/{id}

DELETE /avaliacoes/{id}

Exemplo:

```json
{
  "pessoaId": 1,
  "disciplinaId": 1,
  "nota": 8.5,
  "data": "2026-05-31",
  "ativo": true
}
```

---

# Testes Realizados

Os endpoints foram testados utilizando Postman, validando as operações:

* Criar (POST)
* Listar (GET)
* Atualizar (PUT)
* Excluir (DELETE)

para todas as entidades implementadas.
