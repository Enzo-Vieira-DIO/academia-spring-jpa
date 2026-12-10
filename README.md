# Academia Spring Data JPA

[![Java](https://img.shields.io/badge/Java-11-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-2.7.18-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-2.7.18-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-data-jpa)
[![Maven](https://img.shields.io/badge/Maven-3.8+-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14+-336791?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![H2 Database](https://img.shields.io/badge/H2_Database-2.1+-000000?style=for-the-badge&logo=h2&logoColor=white)](https://www.h2database.com/)
[![OpenFeign](https://img.shields.io/badge/OpenFeign-3.1-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-cloud-openfeign)
[![Swagger](https://img.shields.io/badge/Swagger_OpenAPI-1.6.15-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)](https://springdoc.org/)
[![Lombok](https://img.shields.io/badge/Lombok-1.18.30-4A154B?style=for-the-badge&logo=lombok&logoColor=white)](https://projectlombok.org/)
[![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)

---

## 📖 Sobre o Projeto

API RESTful desenvolvida com **Spring Data JPA** para gerenciamento de uma **academia de ginástica**, com foco em **modelagem de entidades**, **mapeamento objeto-relacional (ORM)** e **consultas avançadas**.

Projeto realizado como desafio prático do módulo **"Conhecendo Spring Data JPA na prática com Java"** da **Formação Java Developer - DIO (Digital Innovation One)**.

---

## 🎯 Funcionalidades

### 🏋️ Gestão de Alunos
- ✅ CRUD completo (Create, Read, Update, Delete)
- ✅ Busca por nome, bairro, cidade, UF, data de nascimento
- ✅ Paginação e ordenação
- ✅ **Query Methods** derivados (`findBy...`)
- ✅ Navegação via relacionamentos (joins automáticos)

### 📝 Gestão de Matrículas
- ✅ CRUD completo
- ✅ Busca por aluno, status (ATIVA/CANCELADA/EXPIRADA), plano
- ✅ Consulta de matrícula ativa por aluno
- ✅ Estatísticas (total de matrículas ativas)

### 📊 Avaliações Físicas
- ✅ CRUD completo
- ✅ Histórico por aluno (ordenado por data)
- ✅ Cálculo automático de **IMC** + classificação
- ✅ Busca da última avaliação por aluno

### 🔍 Consultas Avançadas (Destaque)
- ✅ **Aniversariantes do mês** (Native Query PostgreSQL)
- ✅ **Projeções (DTOs)**: `AlunoResumo` (interface) + `AlunoComIdadeView` (class-based)
- ✅ **Specifications** para filtros dinâmicos
- ✅ **@Query JPQL** com `JOIN FETCH` (evita problema N+1)
- ✅ **@Query Native** para funções específicas do PostgreSQL

### 🌐 Integração Externa
- ✅ **OpenFeign** para consulta de CEP via **ViaCEP** (Strategy Pattern)
- ✅ Cache local de endereços (evita chamadas repetidas)

---

## 🏗️ Arquitetura & Padrões

```
src/main/java/com/dio/academia/
├── AcademiaApplication.java          # Main class + @EnableFeignClients
├── client/
│   └── ViaCepClient.java             # Feign Client (Strategy)
├── controller/
│   ├── AlunoController.java          # REST endpoints alunos
│   ├── AvaliacaoFisicaController.java # REST endpoints avaliações
│   └── MatriculaController.java      # REST endpoints matrículas
├── model/
│   ├── Aluno.java                    # Entidade principal
│   ├── AvaliacaoFisica.java          # Entidade avaliação (IMC automático)
│   ├── Endereco.java                 # Entidade endereço (PK = CEP)
│   └── Matricula.java                # Entidade matrícula
├── repository/
│   ├── AlunoRepository.java          # Query Methods + @Query + Projeções
│   ├── AvaliacaoFisicaRepository.java
│   ├── EnderecoRepository.java
│   └── MatriculaRepository.java      # Navegação via relacionamentos
├── service/
│   ├── AlunoService.java             # Interface (Strategy)
│   ├── AlunoServiceImpl.java         # Facade + buscarOuCriarEndereco
│   ├── AvaliacaoFisicaService.java
│   ├── AvaliacaoFisicaServiceImpl.java
│   ├── MatriculaService.java
│   └── MatriculaServiceImpl.java
└── view/
    └── AlunoComIdadeView.java        # Projeção class-based (idade calculada)
```

### Padrões de Projeto Aplicados
| Padrão | Onde | Descrição |
|--------|------|-----------|
| **Singleton** | `ViaCepClient` | Feign Client gerenciado pelo Spring (instância única) |
| **Strategy** | `AlunoService` + `ViaCepClient` | Interface separa contrato da implementação; Feign como strategy de busca de CEP |
| **Facade** | `AlunoServiceImpl.buscarOuCriarEndereco()` | Simplifica lógica complexa: busca cache → chama ViaCEP → salva → retorna |

---

## 🛠️ Tech Stack

| Categoria | Tecnologias |
|-----------|-------------|
| **Linguagem** | Java 11 |
| **Framework** | Spring Boot 2.7.18 |
| **ORM** | Spring Data JPA / Hibernate |
| **Banco (Dev)** | H2 Database (em memória) |
| **Banco (Prod)** | PostgreSQL 14+ |
| **Migração** | Flyway (configurado) |
| **API Externa** | OpenFeign (ViaCEP) |
| **Documentação** | SpringDoc OpenAPI 1.6.15 (Swagger UI) |
| **Validação** | Bean Validation (Hibernate Validator) |
| **Boilerplate** | Lombok 1.18.30 |
| **Mapeamento** | MapStruct 1.5.5 (preparado) |
| **Build** | Maven 3.8+ |
| **Testes** | JUnit 5 + Mockito |

---

## 🚀 Como Executar

### Pré-requisitos
- Java 11+
- Maven 3.8+

### Opção 1: Maven Wrapper (recomendado)
```bash
# Clone o repositório
git clone https://github.com/Enzo-Vieira-DIO/academia-spring-jpa.git
cd academia-spring-jpa

# Execute
./mvnw spring-boot:run
```

### Opção 2: Maven instalado
```bash
mvn spring-boot:run
```

### Opção 3: JAR
```bash
./mvnw clean package
java -jar target/academia-spring-jpa-1.0.0.jar
```

---

## 📚 Documentação da API

Após iniciar a aplicação, acesse:

| Interface | URL |
|-----------|-----|
| **Swagger UI** | http://localhost:8080/swagger-ui.html |
| **OpenAPI JSON** | http://localhost:8080/v3/api-docs |
| **H2 Console** | http://localhost:8080/h2-console |
| &nbsp;&nbsp;JDBC URL | `jdbc:h2:mem:academiadb` |
| &nbsp;&nbsp;User | `sa` |
| &nbsp;&nbsp;Password | *(vazio)* |

---

## 📌 Endpoints Principais

### Alunos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/alunos` | Criar aluno |
| `GET` | `/alunos` | Listar (paginado) |
| `GET` | `/alunos/sem-paginacao` | Listar todos |
| `GET` | `/alunos/{id}` | Buscar por ID |
| `PUT` | `/alunos/{id}` | Atualizar |
| `DELETE` | `/alunos/{id}` | Deletar |
| `GET` | `/alunos/buscar/nome?nome=João` | Buscar por nome |
| `GET` | `/alunos/buscar/bairro?bairro=Centro` | Buscar por bairro |
| `GET` | `/alunos/buscar/data-nascimento?data=2000-01-15` | Buscar por data nascimento |
| `GET` | `/alunos/aniversariantes` | Aniversariantes do mês |
| `GET` | `/alunos/projecao/resumo-por-bairro?bairro=Centro` | Projeção resumo |
| `GET` | `/alunos/projecao/com-idade` | Projeção com idade |

### Matrículas
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/matriculas` | Criar matrícula |
| `GET` | `/matriculas` | Listar (paginado) |
| `GET` | `/matriculas/{id}` | Buscar por ID |
| `PUT` | `/matriculas/{id}` | Atualizar |
| `DELETE` | `/matriculas/{id}` | Deletar |
| `GET` | `/matriculas/aluno/{alunoId}` | Matrículas do aluno |
| `GET` | `/matriculas/status/{status}` | Por status |
| `GET` | `/matriculas/aluno/{alunoId}/ativa` | Matrícula ativa |
| `GET` | `/matriculas/estatisticas/ativas` | Total ativas |

### Avaliações Físicas
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/avaliacoes` | Criar avaliação |
| `GET` | `/avaliacoes` | Listar (paginado) |
| `GET` | `/avaliacoes/{id}` | Buscar por ID |
| `PUT` | `/avaliacoes/{id}` | Atualizar |
| `DELETE` | `/avaliacoes/{id}` | Deletar |
| `GET` | `/avaliacoes/aluno/{alunoId}` | Histórico do aluno |
| `GET` | `/avaliacoes/aluno/{alunoId}/ultima` | Última avaliação |

---

## 🧪 Exemplos de Requisição

### Criar Aluno
```bash
curl -X POST http://localhost:8080/alunos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "cpf": "12345678901",
    "dataNascimento": "1995-05-20",
    "telefone": "11999998888",
    "email": "joao@email.com",
    "endereco": {
      "cep": "01310100"
    }
  }'
```

### Criar Matrícula
```bash
curl -X POST http://localhost:8080/matriculas \
  -H "Content-Type: application/json" \
  -d '{
    "aluno": { "id": 1 },
    "plano": "Mensal Completo",
    "dataMatricula": "2024-01-15",
    "valorMensalidade": 199.90
  }'
```

### Criar Avaliação Física
```bash
curl -X POST http://localhost:8080/avaliacoes \
  -H "Content-Type: application/json" \
  -d '{
    "aluno": { "id": 1 },
    "dataAvaliacao": "2024-01-20",
    "peso": 75.5,
    "altura": 1.75
  }'
```

---

## 🗄️ Modelo de Dados

```mermaid
erDiagram
    ALUNO ||--o{ ENDERECO : "tem (embedded)"
    ALUNO ||--o{ AVALIACAO_FISICA : "possui"
    ALUNO ||--o{ MATRICULA : "possui"
    ENDERECO {
        String cep PK
        String logradouro
        String bairro
        String cidade
        String uf
        String complemento
    }
    ALUNO {
        Long id PK
        String nome
        String cpf UK
        LocalDate dataNascimento
        String telefone
        String email
    }
    AVALIACAO_FISICA {
        Long id PK
        Long aluno_id FK
        LocalDate dataAvaliacao
        Double peso
        Double altura
        Double imc (calculado)
    }
    MATRICULA {
        Long id PK
        Long aluno_id FK
        String plano
        LocalDate dataMatricula
        String status
        Double valorMensalidade
    }
```

---

## 📂 Estrutura de Pastas

```
academia-spring-jpa/
├── pom.xml
├── README.md
├── LICENSE
├── .gitignore
├── .mvn/wrapper/
├── src/
│   ├── main/
│   │   ├── java/com/dio/academia/
│   │   │   ├── AcademiaApplication.java
│   │   │   ├── client/ViaCepClient.java
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── view/AlunoComIdadeView.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/migration/ (Flyway)
│   └── test/
│       └── java/com/dio/academia/
└── target/
```

---

## 👨‍💻 Autor

**Enzo Vieira**  
🎓 Estudante de Análise e Desenvolvimento de Sistemas (5º semestre) - UniBF  
📍 São Paulo, Brasil

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/enzovieira3012/)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Enzo-Vieira-DIO)
[![Email](https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:enzovieira.trabalho@outlook.com)

---

## 📝 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

## 🙏 Agradecimentos

- **DIO (Digital Innovation One)** pela formação **Java Developer**
- Instrutores do módulo **Spring Data JPA**
- Comunidade **Spring** e **Java** brasileira

---

> *"O trabalho é a realização do possível."* — Maira Kalman

---

**⭐ Se este projeto te ajudou, deixe uma estrela no repositório!**