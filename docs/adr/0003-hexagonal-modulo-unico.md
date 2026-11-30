# ADR-003: Hexagonal em um único módulo Maven
Status: Aceito · Data: 26/11/2026

## Contexto
A arquitetura hexagonal (ADR-002) pode ser organizada em um único módulo
com pacotes ou em vários módulos Maven (domain, application, adapters, app).

## Decisão
Um único módulo Maven, com os pacotes `domain`, `application`,
`adapters.in.web`, `adapters.out.persistence` e `config`,
cada um documentado com `package-info.java`.

## Consequências
- Boas: estrutura simples, um único pom.xml, gerado direto pelo Spring Initializr;
  formato mais comum no mercado para serviços pequenos e médios.
- Ruins: o compilador não impede o `domain` de importar Spring ou JPA;
  a regra depende de disciplina e de um teste ArchUnit (Dia 11).