package src.Sistema;

import java.util.Scanner;
import src.personagens.Personagem;

public class Batalha {
    private Personagem jogador; // Guts
    private Personagem inimigo;
    private Scanner scan;
    private boolean temPublico;
    private double publicoPorcentagem;

    public Batalha(Personagem jogador, Personagem inimigo, Scanner scan, boolean temPublico, double publicoInicial) {
        this.jogador = jogador;
        this.inimigo = inimigo;
        this.scan = scan;
        this.temPublico = temPublico;
        this.publicoPorcentagem = publicoInicial;
    }

    public void iniciar() {
        System.out.println("\n=== QUESTLINE : MATE " + inimigo.getNome() + " ===");
        
        // Reseta vida do inimigo (Guts mantém a vida atual/anterior)
        inimigo.resetVida();

        Dado dado = new Dado(8);
        int rodada = 1;

        // Define quem é o primeiro (mais rápido) e quem é o segundo
        Personagem primeiro, segundo;

        if (jogador.getAtributos().getVelocidade() >= inimigo.getAtributos().getVelocidade()) {
            primeiro = jogador;
            segundo = inimigo;
            System.out.println(">> " + jogador.getNome() + " é mais rápido e tem a iniciativa!");
        } else {
            primeiro = inimigo;
            segundo = jogador;
            System.out.println(">> " + inimigo.getNome() + " é mais rápido e ataca primeiro!");
        }

        // === LOOP DA BATALHA (RODADA COMPLETA) ===
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            
            if (temPublico) {
                System.out.println("\n========== RODADA " + rodada + " (Público: " + (int)publicoPorcentagem + "%) ==========");
            } else {
                System.out.println("\n========== RODADA " + rodada + " ==========");
            }

            // --- 1º ATAQUE (Do personagem mais rápido) ---
            boolean lutaAcabou = realizarAtaque(primeiro, segundo, dado);
            if (lutaAcabou) break; // Se o segundo morreu, sai do loop imediatamente

            // --- 2º ATAQUE (Do personagem mais lento, se estiver vivo) ---
            // Nota: O 'segundo' só ataca se sobreviveu ao primeiro ataque.
            // A verificação é feita dentro de 'realizarAtaque', mas o break acima garante segurança.
            lutaAcabou = realizarAtaque(segundo, primeiro, dado);
            if (lutaAcabou) break; // Se o primeiro morreu, sai do loop

            // --- FIM DA RODADA (Só acontece se ambos sobreviverem aos dois ataques) ---
            
            // Atualiza Público (Plateia fica entediada se ninguém morreu)
            if (temPublico) {
                publicoPorcentagem = Math.max(0, publicoPorcentagem - 5); 
                System.out.println("\n(Fim da rodada... O público espera sangue.)");
                if (publicoPorcentagem < 50) {
                    System.out.println("A plateia começa a vaiar pela demora...");
                }
                System.out.println("Público atual: " + (int)publicoPorcentagem + "%");
            }

            rodada++;
        }
    }
    public double getPublicoFinal() {
        return this.publicoPorcentagem;
    }

    /**
     * Executa um ataque único e retorna TRUE se a luta acabou (alguém morreu).
     */
    private boolean realizarAtaque(Personagem atacante, Personagem defensor, Dado dado) {
        System.out.println("\nVez de " + atacante.getNome() + ". Pressione ENTER para rolar.");
        scan.nextLine();

        int roll = dado.roll();
        System.out.println(atacante.getNome() + " rolou: " + roll);

        // Calcula dano (polimorfismo: usa a lógica específica de Malenia/Pinocchio se necessário)
        int dano = atacante.calcularDano(roll);

        // Aplica dano
        int novaVida = Math.max(0, defensor.getAtributos().getVitalidade() - dano);
        defensor.getAtributos().setVitalidade(novaVida);
        
        System.out.println(">> Vitalidade de " + defensor.getNome() + ": " + novaVida + "/" + defensor.getAtributos().getMaxVitalidade());

        // Verifica morte
        if (!defensor.estaVivo()) {
            System.out.println("\n>>> " + defensor.getNome() + " CAIU! <<<");
            
            // Se tem público, eles comemoram a morte
            if (temPublico) {
                publicoPorcentagem = Math.min(200, publicoPorcentagem + 20); // Bônus por finalização
                System.out.println("A plateia vai à loucura com o golpe final!");
                System.out.println("Público Final: " + (int)publicoPorcentagem + "%");
            }
            return true; // Luta acabou
        }

        return false; // Luta continua
    }
}