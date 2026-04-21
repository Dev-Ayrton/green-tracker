# Projeto - Cidades ESG Inteligentes (Green Tracker)

O **Green Tracker** é uma aplicação desenvolvida para ajudar pequenas e médias empresas a monitorar suas ações de sustentabilidade nas áreas ambiental, social e de governança (ESG). O sistema permite o registro de iniciativas sustentáveis, acompanhamento de impacto e geração de relatórios, utilizando **Java Spring Boot** e **MongoDB**.

---

## 🚀 Como executar localmente com Docker

Siga os passos abaixo para subir o ambiente completo (Aplicação + Banco de Dados):

1. **Pré-requisitos:** Certifique-se de ter o [Docker](https://www.docker.com/) e o [Docker Compose](https://docs.docker.com/compose/) instalados.
2. **Clone o repositório:**
   ```bash
   git clone <url-do-repositorio>
   cd green-tracker
   ```
3. **Subir os serviços:**
   ```bash
   docker-compose up -d --build
   ```
4. **Acessar a aplicação:**
   - A API estará disponível em: `http://localhost:8080/api/empresas`
   - O MongoDB estará rodando na porta: `27017`

---

## ⛓️ Pipeline CI/CD

O projeto utiliza **GitHub Actions** para automatizar o ciclo de vida de desenvolvimento.

### Ferramentas Utilizadas:
- **GitHub Actions:** Orquestração do pipeline.
- **Maven:** Build e gerenciamento de dependências.
- **Docker:** Containerização para deploy consistente.

### Etapas do Pipeline:
1.  **Build & Test:** Compilação do código Java e execução de testes unitários automatizados.
2.  **Deploy Staging:** Ativado automaticamente em pushes para a branch `staging`. Simula o deploy em ambiente de homologação.
3.  **Deploy Production:** Ativado automaticamente em pushes para a branch `main`. Realiza o deploy final em produção.

---

## 🐳 Containerização

A aplicação foi containerizada utilizando uma estratégia de **Multi-stage Build** no Dockerfile para garantir uma imagem final leve e segura.

### Conteúdo do Dockerfile:
- **Stage 1 (Build):** Utiliza `maven:3.8.4-openjdk-17-slim` para compilar o projeto e gerar o JAR.
- **Stage 2 (Runtime):** Utiliza `openjdk:17-jdk-slim` apenas com o JRE necessário para rodar a aplicação, reduzindo a superfície de ataque e o tamanho da imagem.

### Orquestração:
Utilizamos o **Docker Compose** para gerenciar os serviços de aplicação e banco de dados, configurando:
- **Volumes:** Persistência de dados do MongoDB.
- **Networks:** Rede isolada para comunicação entre os containers.
- **Variáveis de Ambiente:** Configuração dinâmica da URI de conexão com o banco.

---

## 📸 Prints do funcionamento

> *Nota: Como este é um ambiente de desenvolvimento local, os prints abaixo representam a estrutura de execução esperada.*

- **Build com Sucesso:** ✅ [Pipeline Green Tracker CI/CD]
- **Deploy Staging:** 🚀 [Staging Environment Active]
- **Deploy Production:** 🌐 [Production Environment Live]

---

## 🛠️ Tecnologias utilizadas

- **Linguagem:** Java 17
- **Framework:** Spring Boot 3.2.0
- **Banco de Dados:** MongoDB (NoSQL)
- **DevOps:** Docker, Docker Compose, GitHub Actions
- **Ferramentas de Build:** Maven
- **Bibliotecas:** Lombok (para redução de boilerplate)
