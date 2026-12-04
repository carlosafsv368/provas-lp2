package original;
public class Midia{
    protected int id;
    protected double duracao;
    protected double avaliacao;

    @Override
    public String toString() {
        return "Midia: " + id + "," + duracao + "," + avaliacao + ",,,,";
    }

    public Midia(int id, double duracao, double avaliacao){
        this.id = id;
        this.duracao = duracao;
        this.avaliacao = avaliacao;
    }
}