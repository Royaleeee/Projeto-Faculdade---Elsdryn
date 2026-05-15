package src.Sistema;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {

            
            // Tenta rodar o jogo
            Jogo jogo = new Jogo();
            jogo.iniciar();
            
        } catch (Exception e) {
            // Se acontecer algum erro inesperado (crash), cai aqui
            System.out.println("Ocorreu um erro fatal no jogo: " + e.getMessage());
            e.printStackTrace(); // Mostra onde foi o erro no código
            
        } finally {
            System.out.println("\nObrigado por jogar. Pressione Enter para sair.");
            new Scanner(System.in).nextLine();
        }
    }
}