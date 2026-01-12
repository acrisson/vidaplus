# VidaPlus - API Documentation

## Visão Geral

API REST completa para gerenciamento de pacientes, profissionais de saúde, consultas, exames, prontuários e telemedicina.

## Tecnologias

- Java 21
- Spring Boot 4.0.0
- Spring Data JPA
- PostgreSQL 
- Lombok

## Configuração do Banco de Dados

Edite o arquivo `src/main/resources/application.properties` para configurar o banco de dados desejado:

### PostgreSQL (configuração atual)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/vidaplus
spring.datasource.username=postgres
spring.datasource.password=acrisson
```

## Endpoints da API

### Pacientes

- **POST** `/api/pacientes` - Criar paciente
- **GET** `/api/pacientes` - Listar todos os pacientes
- **GET** `/api/pacientes/{id}` - Buscar paciente por ID
- **PUT** `/api/pacientes/{id}` - Atualizar paciente
- **DELETE** `/api/pacientes/{id}` - Excluir paciente 

### Profissionais

- **POST** `/api/profissionais` - Criar profissional
- **GET** `/api/profissionais` - Listar todos os profissionais
- **GET** `/api/profissionais/{id}` - Buscar profissional por ID
- **PUT** `/api/profissionais/{id}` - Atualizar profissional
- **DELETE** `/api/profissionais/{id}` - Excluir profissional

### Prontuários

- **POST** `/api/prontuarios` - Criar prontuário
- **GET** `/api/prontuarios` - Listar todos os prontuários
- **GET** `/api/prontuarios/{id}` - Buscar prontuário por ID
- **GET** `/api/prontuarios/paciente/{pacienteId}` - Buscar prontuário por paciente
- **PUT** `/api/prontuarios/{id}` - Atualizar prontuário
- **DELETE** `/api/prontuarios/{id}` - Excluir prontuário

### Consultas

- **POST** `/api/consultas` - Criar consulta
- **GET** `/api/consultas` - Listar todas as consultas
- **GET** `/api/consultas/{id}` - Buscar consulta por ID
- **GET** `/api/consultas/paciente/{pacienteId}` - Listar consultas do paciente
- **GET** `/api/consultas/profissional/{profissionalId}` - Listar consultas do profissional
- **PUT** `/api/consultas/{id}` - Atualizar consulta
- **DELETE** `/api/consultas/{id}` - Excluir consulta

### Exames

- **POST** `/api/exames` - Criar exame
- **GET** `/api/exames` - Listar todos os exames
- **GET** `/api/exames/{id}` - Buscar exame por ID
- **GET** `/api/exames/consulta/{consultaId}` - Listar exames da consulta
- **PUT** `/api/exames/{id}` - Atualizar exame
- **DELETE** `/api/exames/{id}` - Excluir exame

### Telemedicina

- **POST** `/api/telemedicina` - Criar atendimento de telemedicina
- **GET** `/api/telemedicina` - Listar todos os atendimentos
- **GET** `/api/telemedicina/{id}` - Buscar atendimento por ID
- **GET** `/api/telemedicina/paciente/{pacienteId}` - Listar atendimentos do paciente
- **GET** `/api/telemedicina/profissional/{profissionalId}` - Listar atendimentos do profissional
- **PUT** `/api/telemedicina/{id}` - Atualizar atendimento
- **DELETE** `/api/telemedicina/{id}` - Excluir atendimento

## Relacionamentos

- **Paciente ↔ Consulta**: 1:N (Um paciente pode ter várias consultas)
- **Profissional ↔ Consulta**: 1:N (Um profissional pode ter várias consultas)
- **Paciente ↔ Prontuário**: 1:1 (Um paciente tem um prontuário)
- **Consulta ↔ Exame**: 1:N (Uma consulta pode ter vários exames)
- **Paciente ↔ Telemedicina**: 1:N (Um paciente pode ter vários atendimentos)
- **Endereço ↔ Paciente**: 1:1 (Um paciente tem um endereço)
- **Endereço ↔ Profissional**: 1:1 (Um profissional tem um endereço)

## CORS

O CORS está configurado para permitir todas as origens. Para produção, recomenda-se restringir as origens permitidas.

## Exemplos de Requisição

### Criar Paciente

```json
POST /api/pacientes
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao@example.com",
  "cpf": "12345678901",
  "dataNascimento": "1990-01-15",
  "telefone": "(11) 98765-4321",
  "genero": "MASCULINO",
  "endereco": {
    "logradouro": "Rua Exemplo",
    "numero": "123",
    "complemento": "Apto 45",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "estado": "SP",
    "cep": "01234-567"
  }
}
```

### Criar Consulta

```json
POST /api/consultas
Content-Type: application/json

{
  "pacienteId": 1,
  "profissionalId": 1,
  "dataHora": "2024-01-20T14:30:00",
  "tipo": "PRESENCIAL",
  "status": "AGENDADA",
  "motivoConsulta": "Consulta de rotina",
  "observacoes": "Paciente relatou sintomas leves"
}
```

### Criar Exame

```json
POST /api/exames
Content-Type: application/json

{
  "consultaId": 1,
  "nome": "Hemograma Completo",
  "descricao": "Exame de sangue completo",
  "dataSolicitacao": "2024-01-20T14:30:00",
  "status": "SOLICITADO",
  "observacoes": "Jejum de 12 horas necessário"
}
```






