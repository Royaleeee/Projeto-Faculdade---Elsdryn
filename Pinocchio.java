package src.personagens;

public class Pinocchio extends Personagem {
    public Pinocchio() {
        // Vit:3, For:2, Def:2, Vel:4, Mag:0
        super("Pinocchio", 6, 3, 2, 4, 0, new String[]{
             "\n-Das sombras da vila, algo surge",
            "-Mecanismos chiando, ferro triturando pedra",
            "-Movimentos quebrados, como ossos deslocados",
            "_PINNOCHIO - O Filho Inacabado_",
            "-Seu braço mecânico goteja óleo e sangue seco",
            "-Olhos vazios, rasos...",
            "-A insanidade dissolvendo qualquer humanidade",
            "-Ele aponta outra flecha improvisada, feita com os restos de corpos da vila",
            "-Pinocchio sussurra com a voz trêmula...",
            "'Pa...pai?'",
            "-Pinocchio começa a tremer, a fúria toma sua forma frágil",
            "'VOCÊ! VOCÊ ME FEZ ASSIM!'",
            "-Ele solta uma rajada frenética de flechas, erráticas, desesperadas, como um animal ferido atacando o próprio reflexo",
            "-Guts ergue a Dragonslayer, o aço negro refletindo uma lua pálida",
            "A armadura sussurra...",
            "'Corte. Rasgue. Ele quer morrer.'"
        });
    }

    @Override
    public int calcularDano(int roll) {
        if (roll <= 3) {
            System.out.println(this.nome + " errou!");
            return 0;
        } else if (roll < 8) {
            System.out.println(this.nome + " acertou de raspão. Dano: 2");
            return 2; // Dano reduzido
        } else {
            System.out.println(this.nome + " acerta um ponto vital! Dano: 3");
            return 3; // Crítico reduzido
        }
    }
}