import java.rmi.RemoteException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.IntStream;

public class Teste {
  static Map<UUID,String> partidasAtivas = new HashMap<>();

  public static void main(String[] args) throws RemoteException {
    UUID meuID = UUID.randomUUID();
    partidasAtivas.put(meuID,"BANAN");
    System.out.println(Arrays.toString(tentarPalavra(meuID,"FURIA")));
  }
  public static int[] tentarPalavra(UUID idPartida, String tentativa) throws RemoteException {
    if (tentativa.length()<5){
      return null;
    }
    String palavraSecreta = partidasAtivas.get(idPartida);

    int[] index = new int[6];
    for (int i =0 ;i<palavraSecreta.length();i++){
      if (tentativa.charAt(i) == palavraSecreta.charAt(i)){
        index[i] = 2;
      } else if (palavraSecreta.contains(String.valueOf(tentativa.charAt(i)))) {
        index[i] = 1;

      }else{
        index[i] = 0;
      }

    }
    return index;
  }
}

