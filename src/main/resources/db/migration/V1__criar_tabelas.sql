CREATE TABLE usuario (
    id      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome    VARCHAR(120) NOT NULL,
    email   VARCHAR(160) NOT NULL UNIQUE,
    perfil  VARCHAR(20)  NOT NULL CHECK (perfil IN ('CLIENTE', 'ATENDENTE', 'ADMIN'))
);

CREATE TABLE chamado (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    titulo          VARCHAR(120) NOT NULL,
    descricao       TEXT         NOT NULL,
    prioridade      VARCHAR(10)  NOT NULL CHECK (prioridade IN ('CRITICA', 'ALTA', 'MEDIA', 'BAIXA')),
    status          VARCHAR(20)  NOT NULL,
    solicitante_id  BIGINT       NOT NULL REFERENCES usuario (id),
    responsavel_id  BIGINT       REFERENCES usuario (id),
    aberto_em       TIMESTAMP    NOT NULL,
    prazo_sla       TIMESTAMP    NOT NULL,
    resolvido_em    TIMESTAMP,
    versao          BIGINT       NOT NULL DEFAULT 0
);

CREATE INDEX idx_chamado_fila ON chamado (status, prazo_sla);

CREATE TABLE historico_status (
    id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    chamado_id       BIGINT      NOT NULL REFERENCES chamado (id),
    status_anterior  VARCHAR(20),
    status_novo      VARCHAR(20) NOT NULL,
    alterado_por_id  BIGINT      NOT NULL REFERENCES usuario (id),
    alterado_em      TIMESTAMP   NOT NULL
);