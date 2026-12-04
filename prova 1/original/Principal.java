package original;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;


public class Principal {
    ArrayList<String> problemas = new ArrayList<>();
    ArrayList<Midia> midias = new ArrayList<>();
    public void carregaDados(){
        try ( BufferedReader br = new BufferedReader(new FileReader("original/midias.csv"))) {
            int id;
            double duracao;
            double avaliacao;
            double bilheteria;
            int numeroTemporadas;
            int episodiosPorTemp;
            String tema;
            String cabecalho;
            String linha;
            String[] palavra;
            cabecalho = br.readLine(); //simplesmente para pular a primeira linha
            
            while((linha = br.readLine()) != null){
                palavra = linha.split(",", -1);
                id = Integer.parseInt(palavra[0]);
                duracao = Double.parseDouble(palavra[1]);
                avaliacao = Double.parseDouble(palavra[2]);
                if(!palavra[3].isEmpty()){
                    bilheteria = Double.parseDouble(palavra[3]);
                    Filme f = new Filme(id, duracao, avaliacao, bilheteria);
                    midias.add(f);
                }
                if(!palavra[4].isEmpty() && !palavra[5].isEmpty()){
                    numeroTemporadas = Integer.parseInt(palavra[4]);
                    episodiosPorTemp = Integer.parseInt(palavra[5]);
                    Serie s = new Serie(id, duracao, avaliacao, numeroTemporadas, episodiosPorTemp);
                    midias.add(s);
                }
                if(!palavra[6].isEmpty()){
                    tema = palavra[6];
                    Documentario d = new Documentario(id, duracao, avaliacao, tema);
                    midias.add(d);
                }
                if(palavra[3].isEmpty() && palavra[4].isEmpty() && palavra[5].isEmpty() && palavra[6].isEmpty()){
                    Midia m = new Midia(id, duracao, avaliacao);
                    midias.add(m);
                }
                else {
                    problemas.add(linha); //ou seja, se for problema vai para o problemas.csv
                }
                
            }
       } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
       }
    }

    public void salvaFalhas(){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("original/problemas.csv"))) {
            for(String p : problemas){
                bw.write(p);
                bw.newLine();
                bw.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostraTemas(){
        System.out.printf("Temas:");
        for (Midia m : midias){
            if(m instanceof Documentario){
                Documentario d = (Documentario) m;
                System.out.printf("\n-%s", d.getTema());
            }
        }
        System.out.printf("\n");
    }

    public void mostraSucessos(){
        System.out.printf("Sucessos:");
        for(Midia m : midias){
            if (m instanceof Filme){
                Filme f = (Filme) m;
                if(f.ehSucesso()){
                    System.out.printf("\n-%s", f.toString());
                }
            }
        }
        System.out.printf("\n");
    }

    public void mostraRecomendados(){
        System.out.printf("Recomendados:");
        for(Midia m : midias){
            if (m instanceof Documentario){
                Documentario d = (Documentario) m;
                if(d.recomendado()){
                    System.out.printf("\n-%s", d.toString());
                }
            }
        }
        System.out.printf("\n");
    }

    public void tempoTotaldeTemporada(){
        System.out.printf("Tempo total de temporada:");
        for(Midia m : midias){
            if(m instanceof Serie){
                Serie s = (Serie) m;
                System.out.printf("\nA %s tem %f de duracao por temporada", s.toString(), s.tempoDeTemporada());
            }
        }
    }

    public static void main(String[] args) {
        Principal gerenciador = new Principal();
        gerenciador.carregaDados();
        gerenciador.salvaFalhas();

        gerenciador.mostraTemas();
        gerenciador.mostraSucessos();
        gerenciador.mostraRecomendados();

        gerenciador.tempoTotaldeTemporada();
    }
}
