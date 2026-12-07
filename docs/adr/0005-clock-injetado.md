# ADR-0005: Injetar Clock em vez de chamar LocalDateTime.now()

- Status: Aceita
- Responsável: Allana Oliveira
- Data: 2026-12-07

## Contexto
Decisão reconstruída: tomada no Dia 5 (abrir chamado) e registrada depois.
O prazo de SLA é calculado a partir da hora de abertura. Com
LocalDateTime.now() dentro do domínio, o teste não controla a hora e não
dá para verificar o prazo com valores exatos. Em produção o servidor roda em UTC.

## Opções consideradas
1. LocalDateTime.now() no domínio: menos código; teste não controla a hora.
2. Clock injetado no caso de uso, e o "agora" passado ao domínio:
   teste usa Clock.fixed; um parâmetro a mais.
3. Mock estático de tempo: resolve o teste, mas esconde a dependência.

## Decisão
Opção 2. Chamado.abrir(...) recebe o `agora` por parâmetro e o
AbrirChamadoService usa LocalDateTime.now(clock). O bean Clock fica em
config/BeanConfig com o fuso America/Recife. Motivo decisivo: o cálculo
do SLA fica testável com hora exata.

## Consequências
- Fica mais fácil: testes de SLA determinísticos com Clock.fixed.
- Custo aceito: todo caso de uso que usa tempo recebe Clock no construtor.
- Incerto: o fuso fixo não serve para clientes em outros fusos.

## Revisar quando
O sistema atender empresas em mais de um fuso, ou o prazo passar a
considerar horário comercial.

## Referências
- PR do Dia 5 (abrir chamado)
- ADR-0004 (domínio rico)

## Notas para agentes de IA
- Padrão recomendado: LocalDateTime.now(clock) na application; o domínio
  recebe o horário por parâmetro.
- Anti-padrão: LocalDateTime.now() sem clock em domain/ ou application/.
