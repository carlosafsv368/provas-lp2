package servidor;

import comum.Veiculo;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public class GerenciadorDeVeiculos {
    private static GerenciadorDeVeiculos instancia;

    private List<Veiculo> veiculos;
    private String nomeDoArquivo;
    private File arquivo;
     private GerenciadorDeVeiculos(String nomeArquivo) {
        this.veiculos = new ArrayList<Veiculo>();        
        this.nomeDoArquivo = nomeArquivo;
        arquivo = new File(nomeArquivo);
        if(!arquivo.isFile()){
            criarArquivo();
        }
        abrirArquivo();
     }
  
     public Veiculo getVeiculo(int id){        
          try {
            for (Veiculo v : veiculos) {
                if(v.getId() == id)
                    return v;
            }
          
          } catch (IndexOutOfBoundsException  e) {            
            System.err.println(e.getMessage());
            System.err.println(e.getCause());            
          }
          
          System.err.println("Veiculo de indice " + id + " não encontrado.");          
        return null;
     }

    public static GerenciadorDeVeiculos getInstancia() {
        if(instancia == null){
            return instancia = new GerenciadorDeVeiculos("original/servidor/veiculos.csv");
        }
        return instancia;
    }

    private void abrirArquivo() {    	
    	veiculos.clear();    	
    	
        try (BufferedReader br = new BufferedReader(new FileReader(nomeDoArquivo))) {
            String linha;
            String[] dados;
            br.readLine();
            while ((linha = br.readLine()) != null) {
                dados = linha.split(",", -1);
                int id = Integer.parseInt(dados[0]);
                String modelo = dados[1];
                int ano = Integer.parseInt(dados[2]);
                float quilometragem;
                if(dados[3].contains(",")){
                    quilometragem = Float.parseFloat(dados[3].replace(',', '.'));
                } else{
                    quilometragem = Float.parseFloat(dados[3]);
                }
                String cambio = dados[4];
                Veiculo v = new Veiculo(id, modelo, ano, quilometragem, cambio);
                veiculos.add(v);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Fun��o para salvar o ArrayList no arquivo, substituindo o conte�do existente*/
    public void salvarArquivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeDoArquivo))) {
            bw.write("id,modelo,ano,quilometragem,cambio");
            bw.newLine();
            for (Veiculo v : veiculos) {
                bw.write(v.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void criarArquivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeDoArquivo))) {
            bw.write("id,modelo,ano,quilometragem,cambio");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Fun��o para adicionar uma linha ao ArrayList e salvar no arquivo*/
    public void adicionarLinhaESalvar(Veiculo v) {
        veiculos.add(v);
        if(getVeiculo(v.getId()) != null){
            return; //se ja tem nao deve adicionar.
        }
        salvarArquivo();
    }


    // Getter para obter o ArrayList
    public List<Veiculo> getLinhas() {
        return veiculos;
    }

    public void mostraLinhas() {
        for (Veiculo v : veiculos) {
			System.out.println(v);
		}
    }
    
    public  void limparArquivo() {
    	veiculos.clear();
    	salvarArquivo();
    }

    

}
