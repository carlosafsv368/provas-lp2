package servidor;

import comum.Veiculo;
import comum.iServidor;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;

public class Servidor extends UnicastRemoteObject implements iServidor {
    public Servidor() throws RemoteException {}
    GerenciadorDeVeiculos gerenciadorDeVeiculos = GerenciadorDeVeiculos.getInstancia();

    @Override
    public void cadastrarVeiculo(Veiculo veiculo) throws RemoteException {
        gerenciadorDeVeiculos.adicionarLinhaESalvar(veiculo);
    }
    
    @Override
    public Veiculo buscarVeiculo(int id) throws RemoteException {
        return gerenciadorDeVeiculos.getVeiculo(id);
    }

    public static void main(String[] args) {
        Servidor servidor;
        try {
            servidor = new Servidor();
			LocateRegistry.createRegistry(1098);
			Naming.bind("rmi://localhost:1098/Servidor", servidor);			
			System.out.println("Servidor rodando!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
