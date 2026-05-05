# 🏢 CondoHub

O **CondoHub** é um sistema de gestão de condomínios, onde se aprofunda em uma API RESTful robusta. O sistema é focado em automação de processos, segurança de acesso e integridade financeira.

## 🚀 Tecnologias Utilizadas
- **Java 17+**
- **Spring Boot 4**
- **Spring Data JPA**
- **Spring Security & JWT** (Autenticação e Autorização)
- **H2 Database** (Desenvolvimento) / **PostgreSQL** (Planejado para Produção)
- **Maven** (Gerenciador de dependências)

## 🏗️ Arquitetura do Projeto
O projeto utiliza uma arquitetura modular inspirada em **DDD (Domain-Driven Design)**, separada por domínios de negócio na língua inglesa:

- **Core**: Estrutura física (Condomínios, Blocos, Unidades).
- **Resident**: Gestão de moradores.
- **Concierge**: Portaria, Visitantes e Controle de Acesso.
- **Recreation**: Reservas de áreas comuns com validação de colisão de datas.
- **Finance**: Emissão de boletos, gestão de status e pagamentos com precisão decimal (`BigDecimal`).
- **Security**: Infraestrutura de autenticação stateless via Tokens JWT.

## 🛠️ Como Executar
1. Clone o repositório: `git clone https://github.com/luan-pascoal/condohub.git`
2. Importe como projeto Maven na sua IDE preferida.
3. Execute a classe `CondoHubApplication`.
4. A API estará disponível em `http://localhost:8080`.

## 🔒 Segurança
A API está protegida. Para acessar rotas privadas, é necessário:
1. Registrar um usuário em `/api/auth/registrar`.
2. Fazer login em `/api/auth/login` para receber um **Token JWT**.
3. Enviar o token no Header de cada requisição: `Authorization: Bearer <seu_token>`.