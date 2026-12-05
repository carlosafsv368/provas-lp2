package comum;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface iServidor extends Remote {
    public void cadastrarVeiculo(Veiculo veiculo) throws RemoteException;
    public Veiculo buscarVeiculo(int id) throws RemoteException;
}
