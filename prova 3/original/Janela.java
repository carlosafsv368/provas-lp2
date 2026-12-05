package original;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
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
    private JPanel painelBaixo;
    private JPanel antprox;
    private JPanel textos;
    private JLabel titulo;
    private JLabel idL;
    private JLabel produtoL;
    private JLabel custoL;
    private JLabel precoL;
    private JLabel quantidadeL;
    private JLabel tipoL;
    private JTextField id;
    private JTextField produto;
    private JTextField custo;
    private JTextField preco;
    private JTextField quantidade;
    private JTextField tipo;
    private JTextField lucroOuCustoTotal;
    private ImageIcon imagem;
    private JButton proximo;
    private JButton anterior;
    private JRadioButton lucro;
    private JRadioButton custoTotal;
    private Gerenciador gerenciador;
    private ArrayList<Produto> listaDados;

    public Janela(){
        setSize(800, 600);
        setTitle("Produtos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        painelPrincipal = new JPanel(new BorderLayout());
        painelBaixo = new JPanel(new FlowLayout());
        antprox = new JPanel();
        textos = new JPanel(new GridLayout(6, 2));
        titulo = new JLabel("Gerenciador", JLabel.CENTER);
        idL = new JLabel("Id: ");
        produtoL = new JLabel("Produto: ");
        custoL = new JLabel("Custo: ");
        precoL = new JLabel("Preco: ");
        quantidadeL = new JLabel("Quantidade: ");
        tipoL = new JLabel("Tipo: ");
        gerenciador = new Gerenciador();
        listaDados = gerenciador.carregaDados();
        imagem = new ImageIcon();
        instanciarTextos();
        instanciarBotoes();

        painelBaixo.add(lucro);
        painelBaixo.add(custoTotal);
        painelBaixo.add(lucroOuCustoTotal);

        painelPrincipal.add(titulo, BorderLayout.NORTH);

        textos.add(idL);
        textos.add(produtoL);
        textos.add(custoL);
        textos.add(precoL);
        textos.add(quantidadeL);
        textos.add(tipoL);

        textos.add(id);
        textos.add(produto);
        textos.add(custo);
        textos.add(preco);
        textos.add(quantidade);
        textos.add(tipo);
        
        antprox.add(anterior);
        antprox.add(proximo);

        painelPrincipal.add(antprox, BorderLayout.EAST);
        painelPrincipal.add(painelBaixo, BorderLayout.SOUTH);
        painelPrincipal.add(textos, BorderLayout.WEST);
        atualizarTela();

        add(painelPrincipal);
        setVisible(true);
    }

    private void instanciarTextos(){
        id = new JTextField("");
        produto = new JTextField("");
        custo = new JTextField("");
        preco = new JTextField("");
        quantidade = new JTextField("");
        tipo = new JTextField("");
        lucroOuCustoTotal = new JTextField();
        id.setEditable(false);
        produto.setEditable(false);
        custo.setEditable(false);
        preco.setEditable(false);
        quantidade.setEditable(false);
        tipo.setEditable(false);
        lucroOuCustoTotal.setEditable(false);
    }

    private void instanciarBotoes(){
        proximo = new JButton("Próximo");
        proximo.addActionListener(new EscutadorNavegacao());
        anterior = new JButton("Anterior");
        anterior.addActionListener(new EscutadorNavegacao());
        lucro = new JRadioButton("Lucro");
        lucro.addActionListener(this);
        custoTotal = new JRadioButton("Custo total");
        custoTotal.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == lucro){
            lucroOuCustoTotal.setText(listaDados.get(indexAtual).lucro() + "");
        }
        if(e.getSource() == custoTotal){
            lucroOuCustoTotal.setText(listaDados.get(indexAtual).custoTotal() + "");
        }
    }

    private class EscutadorNavegacao implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == proximo) {
                if (indexAtual < listaDados.size() - 1) {
                    indexAtual++;
                    verificarImagem();
                    atualizarTela();
                }
            } 
            else if (e.getSource() == anterior) {
                if (indexAtual > 0) {
                    indexAtual--;
                    verificarImagem();
                    atualizarTela();
                }
            } 
        }
    }

    private void atualizarTela() {
        Produto p = listaDados.get(indexAtual);
        if(indexAtual == 0){
            JOptionPane.showMessageDialog(this, "Voce esta no inicio!");
        }
        if(indexAtual == listaDados.size()){
             JOptionPane.showMessageDialog(this, "Voce esta no fim!");
        }
        String palavras[] = p.toString().split(";", -1);

        id.setText(palavras[0]);
        produto.setText(palavras[1]);
        custo.setText(palavras[2]);
        preco.setText(palavras[3]);
        quantidade.setText(palavras[4]);
        tipo.setText(palavras[5]);
    }

    private void verificarImagem(){
        //if(tipo.getText() == "Alimentos"){
        //    imagem.setImage("original/imagens/Alimentos.png");
        //}
        //if(tipo.getText() == "Bebidas"){
         //   imagem.setImage("original/imagens/Bebidas.png");
        //}
        //if(tipo.getText() == "Brinquedos"){
        //    imagem.setImage("original/imagens/Brinquedos.png");
        //}
        //if(tipo.getText() == "Cosmeticos"){
        //    imagem.setImage("original/imagens/Cosmeticos.png");
        //}
        //if(tipo.getText() == "Eletronicos"){
        //    imagem.setImage("original/imagens/Eletronicos.png");
        //}
        //if(tipo.getText() == "Esportes"){
        //    imagem.setImage("original/imagens/Esportes.png");
        //}
        //if(tipo.getText() == "Limpeza"){
        //    imagem.setImage("original/imagens/Limpeza.png");
       // }
        //if(tipo.getText() == "Livros"){
         //   imagem.setImage("original/imagens/Livros.png");
       // }
        //if(tipo.getText() == "Moveis"){
         //   imagem.setImage("original/imagens/Moveis.png");
        //}
        //if(tipo.getText() == "Roupas"){
         //   imagem.setImage("original/imagens/.png");
        //}
    }

    public static void main(String[] args) {
        new Janela();
    }
}
