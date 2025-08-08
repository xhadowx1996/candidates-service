# Candidates Service (Spring Boot 3 + MySQL + JWT)

## Requisitos
- Docker y Docker Compose
- (Opcional) Maven 3.9+ y Java 17 si querés correr local sin Docker

## Correr con Docker (recomendado)
```bash
docker compose down -v --remove-orphans
docker compose up --build
```

Endpoints útiles:
- Swagger: http://localhost:8080/swagger-ui.html
- Login: POST http://localhost:8080/api/auth/login
  - Body: {"username":"admin","password":"admin123"}
- Crear cliente (requiere JWT): POST http://localhost:8080/api/customers
- Listar: GET http://localhost:8080/api/customers
- Métricas: GET http://localhost:8080/api/customers/metrics

## Correr local sin Docker
1. Levantá MySQL local en 3306 con DB `candidates_db`, user `root`/`root`.
2. Ejecutá:
```bash
mvn clean package -DskipTests
java -jar target/*.jar
```
3. (Opcional) variables:
```
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/candidates_db
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root
JWT_SECRET=seekdevtestmustbepaddeduntil32char!
```

## Seguridad
- Usuarios en memoria:
  - admin/admin123 (ROLE_ADMIN)
  - user/user123 (ROLE_USER)
- Endpoints públicos: `/api/auth/**`, `/swagger-ui/**`, `/v3/api-docs/**`, `/actuator/**`
- Resto requiere `Bearer <token>`
