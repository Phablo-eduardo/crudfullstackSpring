# O que está sendo feito nesta branch (feature/entidades-todas-novas)?

### Objetivo
Adicionar e ajustar todas as entidades do domínio acadêmico, ampliando o modelo de dados para suportar novos relacionamentos e funcionalidades.

---

### Principais mudanças
- Criação das entidades: Professor, Disciplina, Turma, Matricula, Avaliacao, além de ajustes em Pessoa e Curso.
- Definição de atributos, relacionamentos e anotações JPA para cada entidade.
- Atualização dos repositórios, services e controllers para suportar as novas entidades.
- Inclusão de DataLoaders para popular o banco com dados de teste.

---

### Diagrama Conceitual (Entidades)
```mermaid
erDiagram
        PESSOA {
            Long id PK
            String nome
            int ano
        }
        PROFESSOR {
            Long id PK
            String nome
            String especialidade
        }
        DISCIPLINA {
            Long id PK
            String nome
            int cargaHoraria
        }
        TURMA {
            Long id PK
            String nome
            int ano
            boolean ativo
        }
        MATRICULA {
            Long id PK
            Long pessoaId FK
            Long cursoId FK
            String dataMatricula
            boolean ativo
        }
        AVALIACAO {
            Long id PK
            Long pessoaId FK
            Long disciplinaId FK
            double nota
            String data
            boolean ativo
        }
```

---

### Fluxo de execução
1. O sistema agora suporta operações CRUD para todas as entidades do domínio.
2. Controllers e services foram expandidos para lidar com as novas entidades e relacionamentos.
3. DataLoaders populam o banco com dados de exemplo para facilitar testes e desenvolvimento.

---

### Vantagens da abordagem
- Modelo de dados mais completo e realista para o contexto acadêmico.
- Facilita a implementação de regras de negócio mais complexas.
- Permite evoluir o sistema para novas funcionalidades e integrações.

---

> Para exemplos de uso e endpoints, consulte os controllers e a documentação das entidades.
# O que está sendo feito nesta branch (feature/roles-professor-aluno)?

### Objetivo
Adicionar controle de perfis de usuário (roles) para diferenciar permissões e funcionalidades entre Professores e Alunos no sistema acadêmico.

---

### Principais mudanças
- Inclusão de um campo "role" ou "perfil" na entidade Pessoa/Usuario.
- Implementação de lógica para diferenciar operações permitidas para cada perfil.
- Endpoints REST que respeitam as permissões de cada tipo de usuário.
- Possível uso de anotações como `@PreAuthorize` ou validação manual de permissões.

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

### Fluxo de execução
1. O usuário faz login e recebe um token ou sessão com seu perfil (role).
2. Ao acessar endpoints protegidos, o sistema verifica o perfil do usuário.
3. Apenas usuários com o perfil adequado podem acessar determinadas rotas (ex: Professores podem lançar notas, Alunos apenas consultar).

---

### Vantagens da abordagem
- Segurança e controle de acesso centralizados.
- Permite evolução futura para múltiplos perfis e permissões.
- Facilita a implementação de regras de negócio específicas para cada tipo de usuário.

---

> Para exemplos de uso e endpoints protegidos, consulte os controllers e a configuração de segurança do projeto.
# Backend Spring Boot

CRUD com MongoDB Atlas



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