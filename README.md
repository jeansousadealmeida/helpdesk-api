# Helpdesk API

API REST para gerenciamento de chamados técnicos, desenvolvida com Spring Boot e PostgreSQL. O projeto simula o fluxo real de um sistema de suporte técnico: abertura de chamado, atribuição de técnico, controle de status e histórico de atendimento.

## Tecnologias

- Java 17
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Lombok
- Bean Validation

## Funcionalidades

- CRUD de Clientes e Técnicos
- Abertura de chamados vinculados a um cliente
- Atribuição de técnico a um chamado
- Máquina de estados para status do chamado (`ABERTO → EM_ANDAMENTO → RESOLVIDO → FECHADO`), com validação de transições permitidas
- Regra de negócio: chamado só pode ser fechado se tiver técnico atribuído
- Histórico automático de atendimento registrado a cada mudança relevante
- Tratamento global de exceções com respostas de erro padronizadas em JSON

## Modelagem

- **Cliente** — quem abre o chamado
- **Técnico** — quem atende o chamado
- **Chamado** — o ticket em si, com status, prioridade e vínculo com cliente/técnico
- **Histórico de Atendimento** — log de eventos de um chamado

## Decisões técnicas

- **Máquina de estados via `Map<StatusChamado, List<StatusChamado>>`**: evita `if/else` encadeado e deixa explícitas quais transições de status são válidas.
- **PATCH em vez de PUT** para ações como atribuir técnico e alterar status, já que são atualizações parciais do recurso, não substituições completas.
- **Camada de Service separada da Controller**: regras de negócio (validações de transição, geração automática de histórico) ficam isoladas dos endpoints HTTP.
- **Exceções customizadas + `@RestControllerAdvice`**: erros de negócio retornam JSON padronizado com status HTTP apropriado (400, 404), em vez de stacktrace.

## Como rodar localmente

1. Crie um banco PostgreSQL:
```sql
   CREATE DATABASE helpdesk_db;
```
2. Configure as variáveis de ambiente (ou edite direto o `application.properties`):

DB_USERNAME=postgres
DB_PASSWORD=sua_senha


3. Rode o projeto:
```bash
   ./mvnw spring-boot:run
```
4. A API estará disponível em `http://localhost:8080`

## Endpoints principais

| Método | Rota | Descrição |
|---|---|---|
| POST | `/api/clientes` | Cria um cliente |
| POST | `/api/tecnicos` | Cria um técnico |
| POST | `/api/chamados` | Abre um novo chamado |
| PATCH | `/api/chamados/{id}/atribuir-tecnico/{tecnicoId}` | Atribui um técnico ao chamado |
| PATCH | `/api/chamados/{id}/status` | Altera o status do chamado |
| GET | `/api/chamados/{id}/historico` | Lista o histórico de um chamado |

## Autor

Jean Sousa de Almeida
[GitHub](https://github.com/jeansousadealmeida)