package server;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class ServerMain {
  public static void main(String[] args) throws RemoteException, MalformedURLException {
    LocateRegistry.createRegistry(1099);
    TermoServiceImpl termoService = new TermoServiceImpl();
    termoService.adicionarPalavras();
    Naming.rebind("Termo",termoService);
    System.out.println("Servidor Ativo");
  }
}
