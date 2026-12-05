# Prova 04 — Aplicação Cliente-Servidor (Cadastro de Veículos)

Avaliação mensal prática (3º Bimestre) de **Linguagem de Programação 2 (LP2)** focada no desenvolvimento de uma aplicação distribuída **Cliente-Servidor** em Java RMI com interface gráfica Swing para cadastro e consulta centralizada de veículos.

- **Pontuação na avaliação:** `10,0 / 10,0` (nota máxima — mantida apenas a implementação original).

## Arquitetura e Requisitos Implementados

- **Comunicação Remota (Java RMI):** Interface remota `comum.iServidor` implementada por `servidor.Servidor` na porta `1098` (`rmi://localhost:1098/Servidor`) e consumida pela interface `cliente.Janela`.
- **Modelo Serializable (`comum.Veiculo`):** Representa o veículo (`id`, `modelo`, `ano`, `quilometragem`, `cambio`) com formatação em CSV no `toString()`.
- **Instância Única de Persistência (`servidor.GerenciadorDeVeiculos`):** Implementa Singleton (`getInstancia()`) centralizando leitura, validação de `id` duplicado e gravação em `servidor/veiculos.csv`.
- **Interface Gráfica (Swing):** Formulário em `cliente.Janela` para navegar entre registros (`<<<` / `>>>`), consultar por `id` e cadastrar novos veículos.

## Estrutura da Pasta

- **`original/`**: código-fonte desenvolvido durante a avaliação (`Veiculo.java`, `iServidor.java`, `GerenciadorDeVeiculos.java`, `Servidor.java`, `Janela_2.java` e `veiculos.csv`).

## Como Executar

A partir da pasta `prova 4\`:

1. Compile os fontes gerando as classes em `out\`:
   ```powershell
   javac -d out original\comum\Veiculo.java original\comum\iServidor.java original\servidor\GerenciadorDeVeiculos.java original\servidor\Servidor.java original\cliente\Janela_2.java
   ```

2. No terminal 1, inicie o servidor:
   ```powershell
   java -cp out servidor.Servidor
   ```
   Ele sobe o registro RMI na porta `1098`, publica o objeto remoto em `rmi://localhost:1098/Servidor` e acessa a instância única do `GerenciadorDeVeiculos` para gerenciar o `veiculos.csv`. Deixe este terminal aberto enquanto o sistema estiver em uso, pois o cliente depende dele para funcionar.

3. No terminal 2, inicie o cliente:
   ```powershell
   java -cp out cliente.Janela
   ```
   Ele abre a janela gráfica Swing, conecta ao servidor via `Naming.lookup(...)` e dispara as chamadas remotas (`buscarVeiculo` e `cadastrarVeiculo`) conforme você navega ou cadastra veículos na interface. Por isso, o servidor precisa estar rodando antes de abrir o cliente.
````[cite: 3, 4, 5, 6, 7]