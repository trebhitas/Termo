package server;

import java.util.*;

public class BancoPalavras {
  private Random random;
  private Scanner scanner = new Scanner(System.in);
  private List<String> palavras;


  public BancoPalavras() {
    palavras = new ArrayList<>();
    random = new Random();
  }

  public void adicionarPalavras(){
    System.out.println("Quantas palavras deseja adicionar?");
    int qntPalvaras = scanner.nextInt();
    scanner.nextLine();
    for (int i =0 ; i< qntPalvaras;i++){
      System.out.println("Digite a palavra que deseja adicionar");
      palavras.add(scanner.nextLine().toUpperCase(Locale.ROOT));
    }
  }

  public String sortearPalavras(){
    return palavras.get(random.nextInt(palavras.size()));
  }

  public List<String> getPalavras() {
    return palavras;
  }
}
