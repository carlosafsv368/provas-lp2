package original;
public class Serie extends Midia {
    private int numeroTemporadas;
    private int episodiosPorTemp;

    @Override
    public String toString() {
        return "Serie: " + id + "," + duracao + "," + avaliacao + ",," + numeroTemporadas + "," + episodiosPorTemp + ",";
    }

    public Serie(int id, double duracao, double avaliacao, int numeroTemporadas, int episodiosPorTemp){
        super(id, duracao, avaliacao);
        this.numeroTemporadas = numeroTemporadas;
        this.episodiosPorTemp = episodiosPorTemp;
    }

    public double tempoDeTemporada(){
        return duracao/numeroTemporadas;
    }
}
