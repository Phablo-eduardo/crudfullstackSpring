# O que está sendo feito nesta branch (ModoConsultaPesquisa)?

### Objetivo
Adicionar funcionalidades de consulta e pesquisa avançada para as entidades do sistema, permitindo filtrar, buscar e listar registros com critérios dinâmicos via endpoints REST.

---

### Principais mudanças
- Implementação de endpoints de pesquisa para Pessoa e Curso (ex: busca por nome, email, etc.).
- Adição de parâmetros de filtro nas rotas GET.
- Uso de métodos customizados nos repositórios JPA (ex: findByNomeContaining, findByEmail).
- Ajuste nos controllers para aceitar parâmetros de consulta.

---

### Diagrama Conceitual (Consulta/Pesquisa)
```mermaid
sequenceDiagram
	participant User
	participant API
	participant DB
	User->>API: GET /api/pessoas?nome=Ana
	API->>DB: Consulta filtrada (nome LIKE 'Ana%')
	DB-->>API: Lista de pessoas
	API-->>User: Resposta JSON filtrada
```

---

### Fluxo de execução
1. O usuário faz uma requisição GET com parâmetros de filtro (ex: /api/pessoas?nome=Ana).
2. O Controller recebe os parâmetros e chama o Service.
3. O Service utiliza métodos customizados do Repository para buscar dados filtrados.
4. O resultado filtrado é retornado ao usuário em formato JSON.

---

### Vantagens da abordagem
- Permite buscas dinâmicas e flexíveis sem alterar a estrutura do banco.
- Melhora a experiência do usuário ao listar e filtrar dados.
- Facilita a integração com frontends que precisam de pesquisa avançada.

---

> Para exemplos de uso, consulte os endpoints de pesquisa implementados nos controllers.
# Backend Spring Boot

CRUD com MongoDB Atlas