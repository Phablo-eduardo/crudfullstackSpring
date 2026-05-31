# O que est· sendo feito nesta branch (feature/roles-professor-aluno)?

### Objetivo
Adicionar controle de perfis de usu·rio (roles) para diferenciar permissıes e funcionalidades entre Professores e Alunos no sistema acadÍmico.

---

### Principais mudanÁas
- Inclus„o de um campo "role" ou "perfil" na entidade Pessoa/Usuario.
- ImplementaÁ„o de lÛgica para diferenciar operaÁıes permitidas para cada perfil.
- Endpoints REST que respeitam as permissıes de cada tipo de usu·rio.
- PossÌvel uso de anotaÁıes como `@PreAuthorize` ou validaÁ„o manual de permissıes.

---

### Diagrama Conceitual (Perfis)
```mermaid
erDiagram
        USUARIO {
            Long id PK
            String nome
            String email
            String senha
            String role
        }
        PROFESSOR {
            Long id PK
            ...
        }
        ALUNO {
            Long id PK
            ...
        }
```

---

### Fluxo de execuÁ„o
1. O usu·rio faz login e recebe um token ou sess„o com seu perfil (role).
2. Ao acessar endpoints protegidos, o sistema verifica o perfil do usu·rio.
3. Apenas usu·rios com o perfil adequado podem acessar determinadas rotas (ex: Professores podem lanÁar notas, Alunos apenas consultar).

---

### Vantagens da abordagem
- SeguranÁa e controle de acesso centralizados.
- Permite evoluÁ„o futura para m˙ltiplos perfis e permissıes.
- Facilita a implementaÁ„o de regras de negÛcio especÌficas para cada tipo de usu·rio.

---

> Para exemplos de uso e endpoints protegidos, consulte os controllers e a configuraÁ„o de seguranÁa do projeto.
# Backend Spring Boot

CRUD com MongoDB Atlas



### Diagrama das Entidades

> **Aten√ß√£o:** O diagrama abaixo utiliza sintaxe Mermaid. O GitHub pode n√£o renderizar automaticamente para todos os usu√°rios ou tipos de diagrama. Caso n√£o visualize o diagrama, copie o bloco abaixo e cole no [Mermaid Live Editor](https://mermaid.live/) para visualiza√ß√£o gr√°fica.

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