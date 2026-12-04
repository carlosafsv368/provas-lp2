# Prova 02 — Refatoração POO, Herança e Polimorfismo ("Invasores do Espaço")

Avaliação mensal prática de **Linguagem de Programação 2 (LP2)** focada em Programação Orientada a Objetos (extração de classes, herança e polimorfismo com interface), desenho com `SpriteBatch` e liberação explícita de recursos no LibGDX.

## Estrutura da Pasta

- **`original/`**: código entregue durante o tempo da avaliação (nota original: 8,5 / 10,0).
- **`corrigido/`**: versão refatorada corrigindo os apontamentos da avaliação e ajustes identificados nos testes.

## Diagnóstico e Correções Realizadas

| Critério Avaliado | Apontamento na Versão Original | Correção Aplicada (`corrigido/`) |
| :--- | :--- | :--- |
| **1. `Enemy`** | Atualização de posição ainda era feita externamente em `SimpleGame`. | Lógica de atualização encapsulada em método próprio na classe `Enemy`. |
| **4. `remover(GameObject objeto)`** | Método com a assinatura `public void remover(GameObject objeto)` ausente em `SimpleGame`. | Método `remover(GameObject objeto)` criado em `SimpleGame` delegando a liberação de recursos ao objeto. |
| **4. `dispose()` e liberação de recursos** | Iteração sobre `idraw` assumia remoção pela interface em vez de gerenciar `GameObject`. | Coleção de `GameObject` utilizada no `dispose()` para acionar `remover(GameObject)` em cada entidade. |
| **Colisão da bolha e caminhos** | Coleta múltipla em frames consecutivos e falha de caminho ao executar a partir de `prova 2/`. | Adicionado intervalo (`0.25s`) entre coletas da bolha e caminhos dos assets apontando para `corrigido/LibGdxBase-T1/assets/...`. |

## Como Executar

Os comandos abaixo devem ser executados a partir desta pasta (`prova 2/`):

```bash
if (-not (Test-Path "out")) { New-Item -ItemType Directory -Path "out" | Out-Null }
$javaFiles = Get-ChildItem -Path "corrigido" -Filter "*.java" -Recurse | ForEach-Object FullName
javac -cp "corrigido/LibGdxBase-T1/libs/*" -d out $javaFiles
java -cp "out;corrigido/LibGdxBase-T1/libs/*" com.gpjecc.blogspot.chuvagame.DesktopStarter