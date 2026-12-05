# Prova 03 — Interface Gráfica (Swing) e Leitura de CSV

Avaliação prática de **Linguagem de Programação 2 (LP2)** focada na construção de interface gráfica com Java Swing (`JFrame`, `JPanel`, `GridLayout`, `BorderLayout`, `JRadioButton`, `ButtonGroup`, `ImageIcon`), tratamento de eventos com `ActionListener` (incluindo classe interna) e leitura de registros a partir de arquivo CSV.

- **Pontuação na avaliação:** `7,7 / 10,0`

## Estrutura da Pasta

- **`original/`**: código entregue durante o tempo da avaliação (`Gerenciador.java`, `Janela.java` e `Produto.java`).
- **`corrigido/`**: versão refatorada corrigindo todos os apontamentos da avaliação, acompanhada de `produtos.csv` e da pasta `imagens/`.

## Diagnóstico e Correções Realizadas

| Critério Avaliado | Apontamento na Versão Original | Correção Aplicada (`corrigido/`) |
| :--- | :--- | :--- |
| **Posição de labels, campos e botões** | Labels adicionadas todas antes dos `JTextField` no `GridLayout(6, 2)`, desalinhando rótulos e botões. | Adição intercalada de cada `JLabel` com seu respectivo `JTextField` e reorganização dos painéis de navegação e cálculo. |
| **Diálogos de início e fim** | Alerta de início disparado ao abrir a janela e condição inalcançável (`indexAtual == listaDados.size()`). | Exibição de `JOptionPane` apenas ao tentar avançar além de `size() - 1` ou retroceder antes de `0`. |
| **Imagem correspondente ao tipo** | Lógica comentada, comparação com `==` e ausência de componente visual para exibir o `ImageIcon`. | Carregamento dinâmico de `corrigido/imagens/<tipo>.png` exibido em `JLabel` a cada troca de registro. |
| **Botões de rádio (`ButtonGroup` e comando)** | `JRadioButton` sem `ButtonGroup`, verificação via `e.getSource()` e campo `lucroOuCustoTotal` sem largura definida. | Agrupamento com `ButtonGroup`, validação por `e.getActionCommand()` e definição de colunas em `lucroOuCustoTotal`. |

## Como Executar

Os comandos abaixo devem ser executados a partir desta pasta (`prova 3/`):

```bash
javac -d out corrigido\Produto.java corrigido\Gerenciador.java corrigido\Janela.java
java -cp out corrigido.Janela