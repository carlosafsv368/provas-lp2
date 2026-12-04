package corrigido;
public class Filme extends Midia {
    private final double bilheteria;

    public boolean ehSucesso(){
        return (bilheteria > 50) && (super.getAvaliacao()>=7);
    }

    @Override
    public String toString() {
        return "Filme: " + super.toString() + bilheteria + ",,,";
    }

    public Filme(int id, double duracao, double avaliacao, double bilheteria){
        super(id, duracao, avaliacao);
        this.bilheteria = bilheteria;
    }
}
