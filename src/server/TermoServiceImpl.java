package server;

import shared.ITermoService;

import java.rmi.RemoteException;
import java.rmi.server.RMIClientSocketFactory;
import java.rmi.server.RMIServerSocketFactory;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;

public class TermoServiceImpl extends UnicastRemoteObject implements ITermoService {

  private Map<UUID,String> partidasAtivas;
  private BancoPalavras bancoPalavras = new BancoPalavras();
  private Random random;

  protected TermoServiceImpl() throws RemoteException {
    bancoPalavras = new BancoPalavras();
    partidasAtivas = new HashMap<>();
  }

  public void adicionarPalavras(){

    bancoPalavras.adicionarPalavras();
  }

  @Override
  public UUID iniciarPartida() throws RemoteException {
    UUID novoPlayer = UUID.randomUUID();
    partidasAtivas.put(novoPlayer,bancoPalavras.sortearPalavras());
    return novoPlayer;
  }

  @Override
  public int[] tentarPalavra(UUID idPartida, String tentativa) throws RemoteException {
    tentativa = tentativa.toUpperCase();
    if (tentativa.length()<5){
      return null;
    }
    String palavraSecreta = partidasAtivas.get(idPartida);
    char[] rascunho = palavraSecreta.toCharArray();
    int[] index = new int[5];

    for (int i =0 ;i<palavraSecreta.length();i++) {
      if (tentativa.charAt(i) == rascunho[i]) {
        rascunho[i] = '*';
        index[i] = 2;
      } else {
        index[i] = 0;
      }
    }
    for (int j = 0; j < palavraSecreta.length(); j++) {
      if (index[j] == 2){
        continue;
      }
      for (int i = 0; i < rascunho.length; i++) {
        if (rascunho[i] != '*' && rascunho[i] == tentativa.charAt(j)) {
          rascunho[i] = '*';
          index[j] = 1;
          break;
        }
      }
    }
      return index;
  }
}
