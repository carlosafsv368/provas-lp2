# Prova 01 — Hierarquia de Mídias e Processamento de CSV

Avaliação prática de **Linguagem de Programação 2 (LP2)** focada em Programação Orientada a Objetos (herança, classes abstratas e polimorfismo), leitura e escrita de arquivos CSV e tratamento de registros inválidos.

## Estrutura da Pasta

- **`original/`**: código entregue durante o tempo da avaliação (nota original: 7,2 / 10,0).
- **`corrigido/`**: versão refatorada corrigindo todos os apontamentos da avaliação.

## Diagnóstico e Correções Realizadas

| Critério Avaliado | Apontamento na Versão Original | Correção Aplicada (`corrigido/`) |
| :--- | :--- | :--- |
| **1. Encapsulamento** | Campos da classe `Midia` estavam expostos sem modificador `private`. | Atributos de `Midia` alterados para `private` com acesso controlado via getters/setters. |
| **2. Abstração** | A classe base `Midia` foi declarada como concreta. | `Midia` convertida para `public abstract class Midia`, impedindo instanciação direta. |
| **6. `salvaFalhas()`** | Falha na lógica condicional fazia todas as linhas do CSV serem gravadas em `problemas.csv`. | Encadeamento corrigido com `else if` e validação adequada para registrar apenas linhas inválidas. |
| **7. `mostraTemas()`** | Exibia o tema `"Ambiente"` indevidamente a partir de registros incorretos. | Filtragem ajustada para considerar apenas mídias válidas e temas pertencentes ao domínio esperado. |
| **10. `tempoTotaldeTemporada()`** | Cálculo incorreto da duração total das temporadas de séries. | Fórmula e acumulação de episódios/duração corrigidas para refletir o tempo total real da temporada. |

## Como Executar

Os comandos abaixo devem ser executados a partir desta pasta (`prova 1/`):

```bash
javac original/*.java corrigido/*.java
java corrigido.Principal
java original.Principal