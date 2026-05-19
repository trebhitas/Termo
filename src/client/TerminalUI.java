package client;

import shared.EnumColor;

import java.util.Arrays;
import java.util.Scanner;

public class TerminalUI {
  Scanner scanner = new Scanner(System.in);

  String verde = EnumColor.GREEN.color;
  String amarelo = EnumColor.YELLOW.color;
  String cinza = EnumColor.GREY.color;
  String reset = EnumColor.RESET.color;

  void boasVindas(){
    String menu = """
            =============================================================
              _______  ______  _____   __  __   ____  
             |__   __||  ____||  __ \\ |  \\/  | / __ \\ 
                | |   | |__   | |__) || \\  / || |  | |
                | |   |  __|  |  _  / | |\\/| || |  | |
                | |   | |____ | | \\ \\ | |  | || |__| |
                |_|   |______||_|  \\_\\|_|  |_| \\____/ 
                
            =============================================================
            
                    [ ADIVINHE A PALAVRA CERTA EM 6 TENTATIVAS ]
            
            =============================================================
            
            Pressione ENTER para iniciar o jogo...
            """;

    System.out.flush();

    System.out.print(menu);;

    scanner.nextLine();

    System.out.flush();

    System.out.println("O jogo começou! Boa sorte.");

  }
  String lerTentativa(int tentativaAtual){
    System.out.printf("Digite a tentiva %d/6 \n",tentativaAtual);
    return scanner.nextLine();
  }
  String exibirResultado(String palavra,int[] cores){
    StringBuilder palavraColorida = new StringBuilder();
    for (int i = 0; i < 5; i++) {
      String letra = String.valueOf(palavra.charAt(i));
      switch (cores[i]){
        case 1 -> palavraColorida.append(amarelo).append(letra).append(reset);
        case 2 -> palavraColorida.append(verde).append(letra).append(reset);
        case 0 -> palavraColorida.append(cinza).append(letra).append(reset);
      }
    }
    return String.valueOf(palavraColorida);
  }

  void telaVitoria(){
      System.out.println("""
            \n
            =============================================================
             __      __ _____  _______  ____   _____   _____           
             \\ \\    / /|_   _||__   __|/ __ \\ |  __ \\ |_   _|    /\\    
              \\ \\  / /   | |     | |  | |  | || |__) |  | |     /  \\   
               \\ \\/ /    | |     | |  | |  | ||  _  /   | |    / /\\ \\  
                \\  /    _| |_    | |  | |__| || | \\ \\  _| |_  / ____ \\ 
                 \\/    |_____|   |_|   \\____/ |_|  \\_\\|_____|/_/    \\_\\
                                                                     
                       MANDOU BEM DEMAIS! A PALAVRA ESTAVA CERTA!
                       
            =============================================================
            """);
  }
}
