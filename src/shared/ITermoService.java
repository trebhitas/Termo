package shared;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.UUID;

public interface ITermoService extends Remote {

  UUID iniciarPartida() throws RemoteException;
  int[] tentarPalavra(UUID idPartida, String tentativa) throws RemoteException;
}
