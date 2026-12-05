package comum;

import java.io.Serializable;

public class Veiculo implements Serializable{
    private final int id;
    private final String modelo;
    private final int ano;
    private final float quilometragem;
    private final String cambio;

    public Veiculo(int id, String modelo, int ano, float quilometragem, String cambio) {
        this.ano = ano;
        this.cambio = cambio;
        this.id = id;
        this.modelo = modelo;
        this.quilometragem = quilometragem;
    }

    @Override
    public String toString() {
        return id + "," + modelo + "," + ano + "," + quilometragem + "," + cambio;
    }

    public int getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public float getQuilometragem() {
        return quilometragem;
    }

    public String getCambio() {
        return cambio;
    }



    

}
