# ADR-0007: Casos de uso registrados como beans em config/BeanConfig

- Status: Proposta
- Responsável: Allana Oliveira
- Data: 2026-12-07

## Contexto
Decisão reconstruída: tomada no Dia 5 (caso de uso abrir chamado, commit 35e85f6)
e registrada depois.
Pela ADR-0002, domain e application não dependem de Spring. Mas os services
da application (ex.: `AbrirChamadoService`) precisam virar beans para o
controller recebê-los por injeção, e eles dependem de portas de saída
implementadas nos adapters e de um `Clock` (ADR-0005).

## Opções consideradas
1. `@Service` nos services da application e component scan: menos código;
   a application passa a importar Spring, quebrando a ADR-0002.
2. Classe `@Configuration` (config/BeanConfig) que cria os services com `new`
   e métodos `@Bean`: application continua Java puro; uma linha de wiring por
   caso de uso.
3. Anotação própria (ex.: `@UseCase`) na application + filtro no component scan:
   sem wiring manual; a application depende de uma anotação do projeto e o
   scan fica menos óbvio para quem lê.

## Decisão
Opção 2. `BeanConfig` registra o `Clock` e cada caso de uso como bean,
expondo a porta de entrada (`AbrirChamadoUseCase`) e não a classe concreta.
Adapters continuam com estereótipos do Spring (`@RestController`, `@Component`,
`@Mapper(componentModel = "spring")`), porque eles já são a camada de framework.
Motivo decisivo: manter a application sem nenhum import do Spring, com o
wiring visível em um só lugar.

## Consequências
- Fica mais fácil: testar services com `new` e fakes das portas, sem contexto
  Spring; ver todo o wiring em um arquivo.
- Custo aceito: todo caso de uso novo precisa de um método `@Bean` em
  `BeanConfig`; esquecer gera erro na subida da aplicação, não na compilação.
- Incerto: sem Spring na application não há `@Transactional` no service. Hoje
  cada caso de uso faz uma única escrita (transação do Spring Data); quando um
  caso de uso gravar mais de uma coisa, será preciso decidir onde fica a
  transação. Também não há teste ArchUnit garantindo que a application não
  importa Spring.

## Revisar quando
BeanConfig ficar grande (dividir por área), surgir um caso de uso com várias
escritas que precise de transação, ou o projeto virar multi-módulo (ADR-0003).

## Referências
- Commit 35e85f6 (caso de uso e portas para abrir chamado)
- ADR-0002 (arquitetura hexagonal), ADR-0003 (módulo único), ADR-0005 (Clock)

## Notas para agentes de IA
- Padrão recomendado: caso de uso novo = interface em application/port/in,
  service em application/service sem anotações, e um método `@Bean` em
  config/BeanConfig que retorna a interface.
- Anti-padrão: `@Service`, `@Component`, `@Autowired` ou `@Transactional` em
  domain/ ou application/.
