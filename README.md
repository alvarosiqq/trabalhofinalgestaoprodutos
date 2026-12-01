# Sistema de Gestão de Produtos

Projeto acadêmico Full Stack para a disciplina **Frameworks Web II – Unilavras**. Aplicação de cadastro e controle de produtos com categorias, autenticação JWT e documentação Swagger.

## Tecnologias
- Java 25 e Spring Boot
- Spring Data JPA + banco H2
- Spring Security + JWT
- React, Vite, React Router e Axios
- Swagger / OpenAPI

## Funcionalidades
- Cadastro e login de usuário
- CRUD de produtos (criar, listar, editar e excluir)
- Cadastro e listagem de categorias
- Relacionamento Produto–Categoria
- Rotas de API protegidas por JWT
- Documentação interativa Swagger

## Executar localmente

### Backend
Requisitos: JDK 25 e Maven instalado.

```bash
cd backend
mvn spring-boot:run
```
API: http://localhost:8080  
Swagger: http://localhost:8080/swagger-ui/index.html  
Console H2: http://localhost:8080/h2-console

Configuração do H2 no console:
- JDBC URL: `jdbc:h2:file:./data/gestaodb`
- User: `sa`
- Password: (vazio)

Para ambiente real, defina uma chave segura em variável de ambiente `JWT_SECRET` (Base64 de pelo menos 32 bytes). A chave padrão do projeto é apenas para demonstração acadêmica.

### Frontend
Requisitos: Node.js 20+ e npm.

```bash
cd frontend
npm install
npm run dev
```
Abra http://localhost:5173.

Para apontar o frontend para outra API, crie `frontend/.env` com:

```env
VITE_API_URL=http://localhost:8080
```

## Endpoints principais

### Públicos
- `POST /auth/register` – recebe `{ "nome": "Nome", "email": "email@exemplo.com", "senha": "123456" }`
- `POST /auth/login` – recebe `{ "email": "email@exemplo.com", "senha": "123456" }` e retorna JWT

### Protegidos (enviar `Authorization: Bearer <token>`)
- `GET /api/produtos`
- `GET /api/produtos/{id}`
- `POST /api/produtos`
- `PUT /api/produtos/{id}`
- `DELETE /api/produtos/{id}`
- `GET /api/categorias`
- `POST /api/categorias`
- `PUT /api/categorias/{id}`
- `DELETE /api/categorias/{id}`

Exemplo de produto:

```json
{
  "nome": "Teclado",
  "descricao": "Teclado USB",
  "preco": 89.90,
  "quantidade": 10,
  "categoria": { "id": 1 }
}
```

## Entrega e demonstração
1. Crie um repositório público ou privado no GitHub e envie a pasta do projeto.
2. No vídeo de até 5–7 minutos, demonstre cadastro, login, criar/listar/editar/excluir produto e, se possível, acesso ao Swagger.
3. Coloque o link do vídeo no README e envie um arquivo `.txt` ou `.md` com os links do repositório e do vídeo.

## Integrantes
- Álvaro Garcia Siqueira