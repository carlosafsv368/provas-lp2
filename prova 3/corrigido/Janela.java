package corrigido;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class Janela extends JFrame implements ActionListener{
    private int indexAtual = 0;

    private JPanel painelPrincipal;
    private JPanel painelCentro;
    private JPanel painelBaixo;
    private JPanel antprox;
    private JPanel painelTextos;

    private JLabel titulo;
    private JLabel idL;
    private JLabel produtoL;
    private JLabel custoL;
    private JLabel precoL;
    private JLabel quantidadeL;
    private JLabel tipoL;
    private JLabel imagemLabel;

    private JTextField id;
    private JTextField produto;
    private JTextField custo;
    private JTextField preco;
    private JTextField quantidade;
    private JTextField tipo;
    private JTextField lucroOuCustoTotal;

    private JButton proximo;
    private JButton anterior;
    private JRadioButton lucro;
    private JRadioButton custoTotal;
    private ButtonGroup grupoCalculo;

    private Gerenciador gerenciador;
    private ArrayList<Produto> listaDados;

    public Janela(){
        configurarJanela();
        configurarPaineis();
        configurarLabels();
        configurarGerenciador();
        instanciarTextos();
        instanciarBotoes();
        adicionarTextos();
        adicionarPaineis();
        if (listaDados != null && !listaDados.isEmpty()) {
            atualizarTela();
        }

        setVisible(true);
    }

    private void configurarJanela(){
        setSize(800, 600);
        setTitle("Produtos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void configurarPaineis(){
        painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painelCentro = new JPanel(new BorderLayout(15, 10));
        painelBaixo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));   
        antprox = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        painelTextos = new JPanel(new GridLayout(6, 2, 8, 8));
    }

    private void configurarLabels(){
        titulo = new JLabel("Gerenciador", JLabel.CENTER);
        idL = new JLabel("Id:");
        produtoL = new JLabel("Produto:");
        custoL = new JLabel("Custo:");
        precoL = new JLabel("Preco:");
        quantidadeL = new JLabel("Quantidade:");
        tipoL = new JLabel("Tipo:");

        imagemLabel = new JLabel("", JLabel.CENTER);
        imagemLabel.setPreferredSize(new java.awt.Dimension(220, 220));
    }
    
    private void configurarGerenciador(){
        gerenciador = new Gerenciador();
        listaDados = gerenciador.carregaDados();
    }

    private void instanciarTextos() {
        id = new JTextField(15);
        produto = new JTextField(15);
        custo = new JTextField(15);
        preco = new JTextField(15);
        quantidade = new JTextField(15);
        tipo = new JTextField(15);
        lucroOuCustoTotal = new JTextField(12);

        id.setEditable(false);
        produto.setEditable(false);
        custo.setEditable(false);
        preco.setEditable(false);
        quantidade.setEditable(false);
        tipo.setEditable(false);
        lucroOuCustoTotal.setEditable(false);
    }

    private void instanciarBotoes() {
        proximo = new JButton("Próximo");
        proximo.addActionListener(new EscutadorNavegacao());

        anterior = new JButton("Anterior");
        anterior.addActionListener(new EscutadorNavegacao());

        lucro = new JRadioButton("Lucro");
        lucro.setActionCommand("Lucro");
        lucro.addActionListener(this);

        custoTotal = new JRadioButton("Custo Total");
        custoTotal.setActionCommand("Custo Total");
        custoTotal.addActionListener(this);

        grupoCalculo = new ButtonGroup();
        grupoCalculo.add(lucro);
        grupoCalculo.add(custoTotal);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (listaDados == null || listaDados.isEmpty()) {
            return;
        }
        String comando = e.getActionCommand();
        if ("Lucro".equals(comando)) {
            lucroOuCustoTotal.setText(String.valueOf(listaDados.get(indexAtual).lucro()));
        } else if ("Custo Total".equals(comando)) {
            lucroOuCustoTotal.setText(String.valueOf(listaDados.get(indexAtual).custoTotal()));
        }
    }

    private class EscutadorNavegacao implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (listaDados == null || listaDados.isEmpty()) {
                return;
            }
            if (e.getSource() == proximo) {
                if (indexAtual < listaDados.size() - 1) {
                    indexAtual++;
                    atualizarTela();
                } else {
                    JOptionPane.showMessageDialog(Janela.this, "Você está no fim!");
                }
            } else if (e.getSource() == anterior) {
                if (indexAtual > 0) {
                    indexAtual--;
                    atualizarTela();
                } else {
                    JOptionPane.showMessageDialog(Janela.this, "Você está no início!");
                }
            }
        }
    }

    private void adicionarTextos(){
        painelTextos.add(idL);
        painelTextos.add(id);
        painelTextos.add(produtoL);
        painelTextos.add(produto);
        painelTextos.add(custoL);
        painelTextos.add(custo);
        painelTextos.add(precoL);
        painelTextos.add(preco);
        painelTextos.add(quantidadeL);
        painelTextos.add(quantidade);
        painelTextos.add(tipoL);
        painelTextos.add(tipo);
    }

    private void adicionarPaineis(){
        antprox.add(anterior);
        antprox.add(proximo);

        painelCentro.add(painelTextos, BorderLayout.CENTER);
        painelCentro.add(imagemLabel, BorderLayout.EAST);
        painelCentro.add(antprox, BorderLayout.SOUTH);

        painelBaixo.add(lucro);
        painelBaixo.add(custoTotal);
        painelBaixo.add(lucroOuCustoTotal);

        painelPrincipal.add(titulo, BorderLayout.NORTH);
        painelPrincipal.add(painelCentro, BorderLayout.CENTER);
        painelPrincipal.add(painelBaixo, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    private void atualizarTela() {
        Produto p = listaDados.get(indexAtual);
        String[] palavras = p.toString().split(";", -1);

        id.setText(palavras[0]);
        produto.setText(palavras[1]);
        custo.setText(palavras[2]);
        preco.setText(palavras[3]);
        quantidade.setText(palavras[4]);
        tipo.setText(palavras[5]);

        verificarImagem(palavras[5]);

        if (lucro.isSelected()) {
            lucroOuCustoTotal.setText(String.valueOf(p.lucro()));
        } else if (custoTotal.isSelected()) {
            lucroOuCustoTotal.setText(String.valueOf(p.custoTotal()));
        }
    }

    private void verificarImagem(String nomeTipo) {
        String caminho = "corrigido/imagens/" + nomeTipo + ".png";
        ImageIcon iconOriginal = new ImageIcon(caminho);
        if (iconOriginal.getIconWidth() > 0) {
            Image imgRedimensionada = iconOriginal.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            imagemLabel.setIcon(new ImageIcon(imgRedimensionada));
            imagemLabel.setText("");
        } else {
            imagemLabel.setIcon(null);
            imagemLabel.setText("Sem imagem (" + nomeTipo + ")");
        }
    }

    public static void main(String[] args) {
        new Janela();
    }

}
