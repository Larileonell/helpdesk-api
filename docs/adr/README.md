# Registro de decisões (ADRs)

| ADR | Decisão | Status | Data |
|---|---|---|---|
| [0001](0001-dois-repositorios.md) | Dois repositórios: API e web | Aceita | 2026-11-25 |
| [0002](0002-arquitetura-hexagonal.md) | Arquitetura hexagonal | Aceita | 2026-11-25 |
| [0003](0003-hexagonal-modulo-unico.md) | Hexagonal em módulo único | Aceita | 2026-11-26 |
| [0004](0004-dominio-rico.md) | Domínio rico | Aceita | 2026-11-30 |
| [0005](0005-clock-injetado.md) | Injetar Clock em vez de LocalDateTime.now() | Aceita | 2026-12-07 |
| [0006](0006-mapstruct-persistencia.md) | MapStruct para mapear domínio e entidade JPA | Proposta | 2026-12-07 |
| [0007](0007-beans-em-beanconfig.md) | Casos de uso registrados como beans em BeanConfig | Proposta | 2026-12-07 |

## Como criar uma ADR
1. Copie template.md para NNNN-nome-da-decisao.md (próximo número).
2. Abra o PR com Status: Proposta.
3. Depois da revisão, mude para Aceita ou Rejeitada, com motivo e data.
4. Decisão mudou? Escreva uma ADR nova e marque a antiga como
   "Substituída pela ADR-XXXX". Não apague o raciocínio antigo.
