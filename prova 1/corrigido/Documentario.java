package corrigido;
public class Documentario extends Midia {
    private final String tema;

    public boolean recomendado(){
        return super.getAvaliacao()>=8;
    }

    @Override
    public String toString() {
        return "Documentario: " + super.toString() + ",,," + tema;
    }

    public Documentario(int id, double duracao, double avaliacao, String tema){
        super(id, duracao, avaliacao);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }
}
