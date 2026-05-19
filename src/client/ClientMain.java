package client;

import shared.ITermoService;

import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.Arrays;
import java.util.UUID;

public class ClientMain {
  public static void main(String[] args) throws RemoteException, NotBoundException {
    TerminalUI terminalUI = new TerminalUI();
    int[] vitoria = {2,2,2,2,2};
    boolean ganhou = false;
    try {
      ITermoService termoService = (ITermoService) Naming.lookup("rmi://localhost/Termo");
      terminalUI.boasVindas();
      UUID meuId = termoService.iniciarPartida();
      for (int i =1; i<=6 ; i++){
        String tentativa = terminalUI.lerTentativa(i);
        int[] resultadoCores = termoService.tentarPalavra(meuId,tentativa);
        System.out.println(terminalUI.exibirResultado(tentativa,resultadoCores));
        if (Arrays.equals(resultadoCores,vitoria)){
          terminalUI.telaVitoria();
          ganhou = true;
          break;
        }

      }
      if (!ganhou){
        System.out.println("Game Over suas vidas acabaram X.X");
      }
    } catch (Exception e) {
      throw new RuntimeException(e);
    }

  }
}
