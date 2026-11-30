## Modelo de dados

```mermaid
erDiagram
    USUARIO ||--o{ CHAMADO : "abre"
    USUARIO |o--o{ CHAMADO : "atende"
    CHAMADO ||--o{ HISTORICO_STATUS : "registra"
    USUARIO ||--o{ HISTORICO_STATUS : "altera"

    USUARIO {
        long id PK
        string nome
        string email UK
        string perfil "CLIENTE, ATENDENTE ou ADMIN"
    }
    CHAMADO {
        long id PK
        string titulo
        string descricao
        string prioridade "CRITICA, ALTA, MEDIA ou BAIXA"
        string status
        long solicitante_id FK "quem abriu"
        long responsavel_id FK "quem atende (pode ser vazio)"
        datetime aberto_em
        datetime prazo_sla "gravado na abertura"
        datetime resolvido_em "vazio até resolver"
    }
    HISTORICO_STATUS {
        long id PK
        long chamado_id FK
        string status_anterior "vazio na abertura"
        string status_novo
        long alterado_por_id FK
        datetime alterado_em
    }
```