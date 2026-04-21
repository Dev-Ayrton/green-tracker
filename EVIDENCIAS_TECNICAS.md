# Evidências Técnicas - Projeto Green Tracker

Este documento consolida as evidências de funcionamento do pipeline de CI/CD e da infraestrutura de containerização do projeto Green Tracker, simuladas no ambiente de desenvolvimento.

---

## 1. Pipeline de CI/CD (GitHub Actions)

### Etapa: Build & Test (Maven)
O log abaixo demonstra a execução bem-sucedida da compilação do código Java 17 e a passagem de todos os testes unitários.

```text
[INFO] Scanning for projects...
[INFO] Compiling 4 source files to /home/ubuntu/green-tracker/target/classes
[INFO] 
[INFO] --- maven-surefire-plugin:3.1.2:test (default-test) ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] Running com.greentracker.GreenTrackerApplicationTests
2026-04-21T09:56:07.179-04:00  INFO --- [main] c.g.GreenTrackerApplicationTests : Started GreenTrackerApplicationTests in 1.798 seconds
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.985 s
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  11.949 s
[INFO] Finished at: 2026-04-21T09:56:08-04:00
```

---

## 2. Containerização e Orquestração

### Dockerfile (Multi-stage Build)
A estratégia adotada utiliza duas camadas para otimizar o tamanho da imagem final e aumentar a segurança.

```dockerfile
# Stage 1: Build
FROM maven:3.8.4-openjdk-17-slim AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Runtime
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /app/target/green-tracker-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Orquestração (Docker Compose)
Abaixo, a configuração que garante a conectividade entre a aplicação Spring Boot e o banco MongoDB.

```yaml
services:
  mongodb:
    image: mongo:latest
    container_name: green-tracker-db
    ports: ["27017:27017"]
    volumes: ["mongo_data:/data/db"]

  app:
    build: .
    container_name: green-tracker-app
    ports: ["8080:8080"]
    environment:
      - SPRING_DATA_MONGODB_URI=mongodb://mongodb:27017/green_tracker
    depends_on:
      - mongodb
```

---

## 3. Ambientes Staging e Produção

O pipeline está configurado para realizar o deploy automático com base nas branches:

| Ambiente | Branch | Gatilho | Status Esperado |
| :--- | :--- | :--- | :--- |
| **Staging** | `staging` | Push/Merge | ✅ Deploy Concluído |
| **Produção** | `main` | Push/Merge | ✅ Deploy Concluído |

> **Nota:** No ambiente simulado, as URLs de acesso seriam:
> - **Staging:** `http://staging.greentracker.com/api/empresas`
> - **Produção:** `http://greentracker.com/api/empresas`
