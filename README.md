# Encurtador de URL (MVP)

API REST para encurtamento de URLs, desenvolvida como demosntração de Java Moderno (21), Spring Boot, HTML/CSS/JavaScript, Testes Unitario/JUnit/Mockito e Versionamento/Git.

## Tecnologias
- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Banco de Dados H2 (em memória)
- HTML/CSS/JavaScript (Front-end de validação)

## Como rodar
1. Clone o repositório.
2. Importe na sua IDE (IntelliJ).
3. Execute a classe `EncurtadorUrlApplication`.
4. Acesse `http://localhost:8080` no navegador.

## Endpoints
- `POST /api/encurtar`: Recebe `{"originalUrl": "https://..."}` e retorna o link curto.
- `GET /api/{shortCode}`: Redireciona para a URL original.

## Testes
O projeto possui testes unitários para a camada de serviço utilizando JUnit 5 e Mockito.

## Para executar
Para rodar os testes: `mvn test`