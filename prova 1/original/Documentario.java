package original;
public class Documentario extends Midia {
    private String tema;

    public boolean recomendado(){
        return avaliacao>=8;
    }

    @Override
    public String toString() {
        return "Documentario: " + id + "," + duracao + "," + avaliacao + ",,," + tema;
    }

    public Documentario(int id, double duracao, double avaliacao, String tema){
        super(id, duracao, avaliacao);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }
}
