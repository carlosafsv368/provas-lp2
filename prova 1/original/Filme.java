package original;
public class Filme extends Midia {
    private double bilheteria;

    public boolean ehSucesso(){
        return (bilheteria > 50) && (avaliacao>=7);
    }

    @Override
    public String toString() {
        return "Filme: " + id + "," + duracao + "," + avaliacao + "," + bilheteria + ",,,";
    }

    public Filme(int id, double duracao, double avaliacao, double bilheteria){
        super(id, duracao, avaliacao);
        this.bilheteria = bilheteria;
    }
}
