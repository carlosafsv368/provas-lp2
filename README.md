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
| [Prova 02 — Refatoração POO, Herança e Polimorfismo ("Invasores do Espaço")](./prova%202) | Extração de classes, herança, interface (`idraw`), `SpriteBatch`, liberação de recursos no LibGDX e colisão | Encapsulamento em `Enemy`, método `remover(GameObject)`, `dispose()` via `GameObject`, cooldown (`0.25s`) na bolha |
| [Prova 03 — Interface Gráfica (Swing) e Leitura de CSV](./prova%203) | Java Swing (`GridLayout`, `BorderLayout`, `JRadioButton`, `ButtonGroup`, `ImageIcon`), `ActionListener` e leitura de CSV | Alinhamento de labels/campos/botões, diálogos de início/fim, exibição de imagens por tipo, `ButtonGroup` e `getActionCommand()` |
| [Prova 04 — Aplicação Cliente-Servidor (Cadastro de Veículos)](./prova%204) | Java RMI, interface Swing, persistência em texto/CSV e padrão Singleton | Nota máxima (`10,0 / 10,0`) — mantida apenas a implementação original |

## Como Executar

Cada pasta de prova é independente. Para compilar e executar qualquer avaliação, entre no diretório correspondente e rode os arquivos a partir dele, seguindo as instruções do README da pasta correspondente.
