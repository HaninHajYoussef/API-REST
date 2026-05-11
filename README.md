# Projet Étudiants — Partie 4

## Nouveautés
- Tests unitaires JUnit 5 + Mockito (couverture >= 80% via JaCoCo)
- Tests d'intégration avec Testcontainers (PostgreSQL réel)
- Tests E2E avec Cypress
- Tests de stress avec Gatling
- Micro service d'authentification (Node.js + Express + MongoDB + JWT)
- Intégration GitHub Actions CI/CD
- Intégration GitHub <-> Jira + Xray

## Lancement

```bash
git checkout -b version-4
docker compose up --build
```

## URLs

| URL | Description |
|-----|-------------|
| http://localhost:3000 | Frontend Next.js |
| http://localhost:8080/api/etudiants | API Gateway -> étudiants |
| http://localhost:8080/api/notes | API Gateway -> notes |
| http://localhost:8761 | Eureka Dashboard |
| http://localhost:3001/auth/register | Inscription |
| http://localhost:3001/auth/login | Connexion JWT |
| http://localhost:8081/swagger-ui.html | Swagger étudiants |
| http://localhost:8082/swagger-ui.html | Swagger notes |

## Tests

```bash
# Tests unitaires + intégration + couverture JaCoCo
cd api-spring-boot && mvn verify

# Tests E2E Cypress (stack lancée)
cd frontend && npx cypress run

# Tests de stress Gatling
cd api-spring-boot && mvn gatling:test
```

## Auth Service

```bash
# Inscription
curl -X POST http://localhost:3001/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password123"}'

# Connexion
curl -X POST http://localhost:3001/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password123"}'
```

## Convention Git

```bash
git checkout -b feature/PROJ-XX-description
git commit -m "PROJ-XX : description du changement"
```
