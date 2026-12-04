package corrigido;
public abstract class Midia{
    private final int id;
    private final double duracao;
    private final double avaliacao;

    @Override
    public String toString() {
        return id + "," + duracao + "," + avaliacao + ",,,,";
    }

    public Midia(int id, double duracao, double avaliacao){
        this.id = id;
        this.duracao = duracao;
        this.avaliacao = avaliacao;
    }

    public int getId() {
        return id;
    }

    public double getDuracao() {
        return duracao;
    }

    public double getAvaliacao() {
        return avaliacao;
    }
}