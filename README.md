# Provas Práticas — Linguagem de Programação 2 (Java)

Repositório dedicado às provas práticas da disciplina de **Linguagem de Programação 2 (LP2)** do curso Técnico em Informática (CEFET-MG — Campus Contagem).

## Objetivo

Cada avaliação está organizada em duas versões para documentar o raciocínio sob restrição de tempo e o processo posterior de revisão e depuração:

- **`original/`**: código desenvolvido durante o tempo limitado da prova.
- **`corrigido/`**: versão refatorada com correção de bugs lógicos, tratamento de exceções e ajustes de boas práticas.

## Índice de Provas

| Prova | Tema / Conteúdos Avaliados | Principais Correções |
| :--- | :--- | :--- |
| [Prova 01 — Hierarquia de Mídias](./prova%201) | Herança, classes abstratas, polimorfismo (`instanceof`), leitura e escrita de CSV | Encadeamento condicional (`else if`), validação de registros inválidos e formatação de saída |

## Como Executar

Cada pasta de prova é independente. Para compilar e executar qualquer avaliação, entre no diretório correspondente e rode os pacotes `original` ou `corrigido` a partir dele:

Exemplo da prova 1:
```bash
cd "prova 1"
javac original/*.java corrigido/*.java
java corrigido.Principal
