# ADR-0006: MapStruct para mapear domínio e entidade JPA

- Status: Proposta
- Responsável: Allana Oliveira
- Data: 2026-12-07

## Contexto
Decisão reconstruída: tomada no Dia 6 (adapter de persistência, commit 85cdf70)
e registrada depois.
Pela ADR-0002 e pela ADR-0004, o domínio não conhece JPA: `Chamado` é um
modelo rico, sem setters públicos, e `ChamadoJpaEntity` fica em
adapters/out/persistence. É preciso converter entre os dois nos dois sentidos,
e esse código cresce a cada campo novo. A entidade tem um campo a mais
(`versao`, com `@Version`) que não existe no domínio.

## Opções consideradas
1. Mapeamento manual nos dois sentidos: sem dependência e explícito;
   código repetitivo, e esquecer um campo novo só aparece em tempo de execução.
2. ModelMapper (reflexão em tempo de execução): pouco código; erros só aparecem
   rodando, é mais lento e não lida bem com construtor/factory sem setters.
3. MapStruct (gera o código na compilação): rápido, sem reflexão, o código gerado
   pode ser lido em target/generated-sources; uma dependência e um annotation
   processor a mais no build.

## Decisão
Opção 3, MapStruct 1.6.3, com `@Mapper(componentModel = "spring")` em
`ChamadoMapper`, dentro de adapters/out/persistence.
- Domínio → entidade (`toEntity`): gerado pelo MapStruct, com
  `@Mapping(target = "versao", ignore = true)`.
- Entidade → domínio (`toDomain`): método `default` escrito à mão que chama
  `Chamado.reconstituir(...)`, porque o domínio não tem setters nem construtor
  público (ADR-0004).
Motivo decisivo: o mapeamento é gerado e verificado na compilação, e o domínio
continua sem saber que o mapper existe.

## Consequências
- Fica mais fácil: adicionar campos na ida para o banco; o código gerado é
  legível e depurável.
- Custo aceito: annotation processor no maven-compiler-plugin; o sentido
  entidade → domínio continua manual e precisa ser atualizado a cada campo novo
  em `reconstituir`.
- Incerto: hoje `versao` é ignorado na ida e chega nulo à entidade. O Spring Data
  trata uma entidade com `@Version` nulo como nova, então salvar um chamado já
  existente não vai se comportar como atualização com locking otimista. Precisa
  ser resolvido (o domínio carregar a versão, ou o adapter buscar a entidade antes
  de alterar) quando entrar o primeiro caso de uso que altera um chamado.

## Revisar quando
Entrarem casos de uso de atualização (tratar `versao`), o domínio ganhar
objetos aninhados que deixem o mapeamento manual grande, ou o MapStruct
deixar de ser compatível com a versão do Java/Boot.

## Referências
- Commit 85cdf70 (adapter JPA e mapper MapStruct para Chamado)
- ADR-0002 (arquitetura hexagonal), ADR-0004 (domínio rico)
- https://mapstruct.org/documentation/stable/reference/html/

## Notas para agentes de IA
- Padrão recomendado: mappers ficam no adapter (adapters/out/persistence),
  com `componentModel = "spring"`; domínio volta sempre por
  `Chamado.reconstituir(...)`.
- Anti-padrão: anotar classes de domain/ com MapStruct, criar setters no domínio
  só para o mapper funcionar, ou usar ModelMapper/reflexão.
