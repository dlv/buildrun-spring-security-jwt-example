# buildrun-spring-security-jwt-example

- Link de referência [
Guia Definitivo: Spring Security 6 + JWT + OAUTH 2 | AUTENTICAÇÃO NA PRÁTICA](https://youtu.be/nDst-CRKt_k?si=axTVh-jUmOnSzMRC)


## Controle de autenticação e autorização

O fluxo separa as funcionalidades públicas das operações protegidas. No login, a camada de segurança autentica o usuário e emite um token JWT. Nas requisições protegidas, valida o token e verifica se o papel do usuário permite a operação.

```mermaid
flowchart LR
    Anon["Usuário normal"]
    User["Usuário autenticado<br/>ROLE_USER"]
    Admin["Administrador<br/>ROLE_ADMIN"]

    subgraph Security["Camada de segurança"]
        Authn["Validação de usuário<br/>(autenticação)"]
        Issue["Emissão do token JWT"]
        Token["Validação do token"]
        Authz["Validação de permissão<br/>(autorização)"]
    end

    subgraph Features["Funcionalidades"]
        Register["Criar nova conta"]
        Feed["Feed público"]
        Login["Login"]
        Create["Criação de tweet"]
        Delete["Deleção de tweet"]
    end

    Anon --> Register
    Anon --> Feed
    Anon --> Login --> Authn --> Issue
    Issue --> User
    Issue --> Admin
    User -->|Requisição com Bearer token| Token
    Admin -->|Requisição com Bearer token| Token
    Token --> Authz
    Authz -->|ROLE_USER ou ROLE_ADMIN| Create
    Authz -->|ROLE_ADMIN| Delete
```
