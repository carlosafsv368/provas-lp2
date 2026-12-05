package original;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Gerenciador {
    private ArrayList<Produto> produtos;
    public ArrayList<Produto> carregaDados(){
        String linha;
        String palavras[];
        String cabecalho;
        String numero;
        Float custo;
        Float preco;
        int quantidade;
        produtos = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader("original/produtos.csv"))){
            cabecalho = br.readLine();
            while((linha = br.readLine()) != null){
                palavras = linha.split(";", -1);
                int id = Integer.parseInt(palavras[0]);
                String produto = palavras[1];
                if(!palavras[2].isEmpty()){
                    numero = palavras[2].replace(',', '.');
                    custo = Float.parseFloat(numero);
                } else {
                    custo = 0f;
                }
                if(!palavras[3].isEmpty()){
                    numero = palavras[3].replace(',', '.');
                    preco = Float.parseFloat(numero);
                } else {
                    preco = 0f;
                }
                if(!palavras[4].isEmpty()){
                    quantidade = Integer.parseInt(palavras[4]);
                } else{
                    quantidade = 0;
                }
                
                String tipo = palavras[5];
                Produto p = new Produto(id, produto, custo, preco, quantidade, tipo);
                produtos.add(p);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        } 

        return produtos;
    }
}
