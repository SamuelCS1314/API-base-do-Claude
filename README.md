# Sacchelli API (teste)

API básica em Java 21 + Spring Boot, pronta para deploy no Render.

## Rotas

| Método | Rota             | Descrição                                   |
|--------|------------------|---------------------------------------------|
| GET    | /api/health      | Verifica se a API está no ar                |
| GET    | /api/usuarios    | Lista usuários (em memória)                 |
| POST   | /api/usuarios    | Cria usuário `{"nome":"..","departamento":".."}` |
| POST   | /api/catraca     | Webhook (exige header `X-Webhook-Token`)    |
| GET    | /api/catraca     | Lista eventos recebidos                     |

## Rodar local

Com Maven e Java 21 instalados:

```bash
mvn spring-boot:run
```

Ou com Docker:

```bash
docker build -t sacchelli-api .
docker run -p 8080:8080 sacchelli-api
```

Teste: http://localhost:8080/api/health

## Subir no GitHub

```bash
git init
git add .
git commit -m "API de teste"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/SEU_REPO.git
git push -u origin main
```

## Deploy no Render

1. Acesse https://render.com e entre com sua conta do GitHub.
2. **New +** → **Web Service** → selecione o repositório.
3. Configure:
   - **Language:** Docker (o Render usa o `Dockerfile` da raiz)
   - **Branch:** main
   - **Instance Type:** Free (para teste)
4. Em **Advanced**:
   - **Health Check Path:** `/api/health`
   - **Environment Variables:**
     - `CATRACA_TOKEN` = um segredo seu
     - `CORS_ORIGINS` = URL do seu front (ex.: `https://meu-app.vercel.app`)
5. **Create Web Service**. O primeiro build leva alguns minutos.
6. Teste a URL gerada: `https://SEU-SERVICO.onrender.com/api/health`

> No plano gratuito o serviço hiberna após um período sem uso, e a primeira
> requisição depois disso pode demorar bastante.

## Testando com curl

```bash
curl https://SEU-SERVICO.onrender.com/api/usuarios

curl -X POST https://SEU-SERVICO.onrender.com/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nome":"Joao","departamento":"TI"}'

curl -X POST https://SEU-SERVICO.onrender.com/api/catraca \
  -H "Content-Type: application/json" \
  -H "X-Webhook-Token: SEU_TOKEN" \
  -d '{"usuarioId":"1","horario":"2026-11-27T10:00:00","tipo":"entrada"}'
```

## Próximos passos

- Trocar os dados em memória por PostgreSQL (Render oferece um) com Spring Data JPA.
- Restringir `CORS_ORIGINS` ao domínio do front.
- No front (Vercel), usar `rewrites` no `vercel.json` para apontar `/api/*` para esta API.
