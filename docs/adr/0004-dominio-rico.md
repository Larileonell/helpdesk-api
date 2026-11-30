# ADR-004: Domínio rico
Status: Aceito · Data: 30/11/2026

## Contexto
O helpdesk tem regras importantes: prazo de SLA por prioridade, transições
de status permitidas, quem pode assumir um chamado e chamado fechado que não
pode ser alterado. Precisamos decidir onde essas regras ficam.

## Decisão
Domínio rico: as classes do pacote `domain` protegem as próprias regras.
- Sem setters livres; mudanças acontecem por métodos de negócio
  (ex.: `iniciarAtendimento`, `resolver`, `fechar`), que validam antes de alterar.
- Enums com comportamento: `Prioridade` sabe o prazo do SLA,
  `StatusChamado` sabe as transições permitidas, `Perfil` sabe quem pode assumir.
- Regra violada lança exceção de domínio (ex.: `TransicaoInvalidaException`).
- O prazo do SLA é calculado na abertura e gravado.

## Consequências
- Boas: regras num lugar só e impossíveis de burlar; testes unitários puros e rápidos;
  código que fala a língua do negócio.
- Ruins: mais código pensado (construtores, validações, métodos de negócio);
  o modelo de domínio fica separado da entidade JPA, com um mapeamento entre eles.