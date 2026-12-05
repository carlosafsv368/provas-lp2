package original;
public class Produto {
    private int id;
    private String produto;
    private float custo;
    private float preco;
    private int quantidade;
    private String tipo;

    public Produto(int id, String produto, float custo, float preco, int quantidade, String tipo) {
        this.id = id;
        this.produto = produto;
        this.custo = custo;
        this.preco = preco;
        this.quantidade = quantidade;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return id + ";" + produto + ";" + custo + ";" + preco + ";" + quantidade + ";" + tipo;
    }

    public Float lucro(){
        return preco-custo;
    }

    public Float custoTotal(){
        return custo*quantidade;
    }
}
