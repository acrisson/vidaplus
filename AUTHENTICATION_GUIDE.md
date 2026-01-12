# Guia de Autenticação - VidaPlus

## Visão Geral

O sistema agora possui autenticação baseada em sessão HTTP. Cada usuário precisa fazer login para acessar as diferentes partes do sistema, e o acesso é controlado por roles (permissões).

## Roles Disponíveis

- **ROLE_PACIENTE** - Acesso a pacientes, consultas, prontuários e telemedicina
- **ROLE_PROFISSIONAL** - Acesso completo a todos os recursos (exceto admin)
- **ROLE_ADMIN** - Acesso total ao sistema

## Endpoints de Autenticação

### 1. Criar Conta (Registro)

```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "joao.silva",
  "password": "senha123",
  "roles": ["ROLE_PACIENTE"]
}
```

**Resposta de Sucesso (201):**
```json
{
  "id": 1,
  "username": "joao.silva",
  "roles": ["ROLE_PACIENTE"],
  "message": "Usuário criado com sucesso",
  "success": true
}
```

**Nota:** Se não especificar roles, o padrão é `ROLE_PACIENTE`.

### 2. Login

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "joao.silva",
  "password": "senha123"
}
```

**Resposta de Sucesso (200):**
```json
{
  "success": true,
  "message": "Login realizado com sucesso",
  "userId": 1,
  "username": "joao.silva",
  "roles": ["ROLE_PACIENTE"]
}
```

**Importante:** O login cria uma sessão HTTP. O frontend deve manter os cookies de sessão enviados pelo servidor.

### 3. Verificar Usuário Atual

```http
GET /api/auth/me
```

**Resposta de Sucesso (200):**
```json
{
  "userId": 1,
  "username": "joao.silva",
  "roles": ["ROLE_PACIENTE"]
}
```

### 4. Logout

```http
POST /api/auth/logout
```

**Resposta de Sucesso (200):**
```json
{
  "success": true,
  "message": "Logout realizado com sucesso"
}
```

### 5. Gerenciar Usuários (Admin)

```http
# Listar todos os usuários
GET /api/auth/users

# Buscar usuário por ID
GET /api/auth/users/{id}

# Atualizar roles de um usuário
PUT /api/auth/users/{id}/roles
Content-Type: application/json

{
  "roles": ["ROLE_PROFISSIONAL"]
}

# Deletar usuário
DELETE /api/auth/users/{id}
```

## Controle de Acesso por Endpoint

### Pacientes
- **Endpoint:** `/api/pacientes/**`
- **Permissões:** ROLE_PACIENTE, ROLE_PROFISSIONAL, ROLE_ADMIN

### Profissionais
- **Endpoint:** `/api/profissionais/**`
- **Permissões:** ROLE_PROFISSIONAL, ROLE_ADMIN

### Consultas
- **Endpoint:** `/api/consultas/**`
- **Permissões:** ROLE_PACIENTE, ROLE_PROFISSIONAL, ROLE_ADMIN

### Exames
- **Endpoint:** `/api/exames/**`
- **Permissões:** ROLE_PROFISSIONAL, ROLE_ADMIN

### Prontuários
- **Endpoint:** `/api/prontuarios/**`
- **Permissões:** ROLE_PACIENTE, ROLE_PROFISSIONAL, ROLE_ADMIN

### Telemedicina
- **Endpoint:** `/api/telemedicina/**`
- **Permissões:** ROLE_PACIENTE, ROLE_PROFISSIONAL, ROLE_ADMIN

## Como Usar no Frontend

### Exemplo em JavaScript (fetch)

```javascript
// 1. Registrar novo usuário
async function register(username, password, roles = ["ROLE_PACIENTE"]) {
  const response = await fetch('http://localhost:8080/api/auth/register', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    credentials: 'include', // Importante para manter sessão
    body: JSON.stringify({ username, password, roles })
  });
  return await response.json();
}

// 2. Fazer login
async function login(username, password) {
  const response = await fetch('http://localhost:8080/api/auth/login', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    credentials: 'include', // Importante para manter sessão
    body: JSON.stringify({ username, password })
  });
  return await response.json();
}

// 3. Verificar usuário logado
async function getCurrentUser() {
  const response = await fetch('http://localhost:8080/api/auth/me', {
    credentials: 'include' // Envia cookies de sessão
  });
  
  if (response.status === 401) {
    // Usuário não autenticado
    return null;
  }
  
  return await response.json();
}

// 4. Fazer logout
async function logout() {
  const response = await fetch('http://localhost:8080/api/auth/logout', {
    method: 'POST',
    credentials: 'include'
  });
  return await response.json();
}

// 5. Fazer requisições autenticadas
async function getPacientes() {
  const response = await fetch('http://localhost:8080/api/pacientes', {
    credentials: 'include' // Envia cookies de sessão
  });
  return await response.json();
}
```

### Exemplo com Axios

```javascript
import axios from 'axios';

// Configurar axios para sempre enviar cookies
axios.defaults.withCredentials = true;

// Registrar
const register = async (username, password, roles) => {
  const response = await axios.post('http://localhost:8080/api/auth/register', {
    username,
    password,
    roles
  });
  return response.data;
};

// Login
const login = async (username, password) => {
  const response = await axios.post('http://localhost:8080/api/auth/login', {
    username,
    password
  });
  return response.data;
};

// Verificar usuário atual
const getCurrentUser = async () => {
  try {
    const response = await axios.get('http://localhost:8080/api/auth/me');
    return response.data;
  } catch (error) {
    if (error.response?.status === 401) {
      return null; // Não autenticado
    }
    throw error;
  }
};

// Logout
const logout = async () => {
  const response = await axios.post('http://localhost:8080/api/auth/logout');
  return response.data;
};
```

## Fluxo de Autenticação no Frontend

1. **Página de Login:**
   - Usuário insere username e password
   - Chama `/api/auth/login`
   - Se sucesso, redireciona para página principal
   - Armazena informações do usuário (opcional)

2. **Verificação de Autenticação:**
   - Ao carregar a aplicação, chama `/api/auth/me`
   - Se retornar 401, redireciona para login
   - Se retornar dados, permite acesso

3. **Controle de Acesso por Página:**
   - Verifica as roles do usuário
   - Mostra/oculta links/menus baseado nas roles
   - Impede acesso a páginas não autorizadas

4. **Logout:**
   - Chama `/api/auth/logout`
   - Limpa dados locais (se armazenados)
   - Redireciona para login

## Tratamento de Erros

### 401 Unauthorized
- Usuário não está autenticado
- Redirecionar para página de login

### 403 Forbidden
- Usuário está autenticado mas não tem permissão
- Mostrar mensagem de acesso negado

### 400 Bad Request
- Dados inválidos na requisição
- Mostrar mensagens de erro específicas

## Exemplos de Roles

### Criar Usuário Paciente
```json
{
  "username": "paciente1",
  "password": "senha123",
  "roles": ["ROLE_PACIENTE"]
}
```

### Criar Usuário Profissional
```json
{
  "username": "medico1",
  "password": "senha123",
  "roles": ["ROLE_PROFISSIONAL"]
}
```

### Criar Usuário Admin
```json
{
  "username": "admin",
  "password": "senha123",
  "roles": ["ROLE_ADMIN"]
}
```

### Criar Usuário com Múltiplas Roles
```json
{
  "username": "superuser",
  "password": "senha123",
  "roles": ["ROLE_PACIENTE", "ROLE_PROFISSIONAL", "ROLE_ADMIN"]
}
```

#




