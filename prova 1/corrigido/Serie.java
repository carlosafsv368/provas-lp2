package corrigido;
public class Serie extends Midia {
    private final int numeroTemporadas;
    private final int episodiosPorTemp;

    @Override
    public String toString() {
        return "Serie: " + super.toString() + ",," + numeroTemporadas + "," + episodiosPorTemp + ",";
    }

    public Serie(int id, double duracao, double avaliacao, int numeroTemporadas, int episodiosPorTemp){
        super(id, duracao, avaliacao);
        this.numeroTemporadas = numeroTemporadas;
        this.episodiosPorTemp = episodiosPorTemp;
    }

    public double tempoTotalDeTemporada(){
        return super.getDuracao()*episodiosPorTemp;
    }
}
