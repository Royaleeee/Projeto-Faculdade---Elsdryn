package src.personagens;

public class Malenia extends Personagem {
    public Malenia() {
        // Vit:5, For:4, Def:4, Vel:5, Mag:1
        super("Malenia", 15, 5, 4, 5, 1, new String[]{
             "\n-Os céus, antes pesados e silenciosos, estremecem com o rugido primal de Guts.",
            "-Seus pulmões rasgam o ar com tamanha fúria que as arquibancadas e as colunas do coliseu vibram",
            "-Mas o ar muda...",
            "-Um cheiro invade o espaço - pútrido, doce e amargo, como flores apodrecendo em carne viva.",
            "-O chão racha. A luz se corrompe.",
            "-E então - um silêncio absoluto",
            "...",
            "-Num piscar, um rastro dourado e carmesim golpeia o espaço atrás de Guts.",
            "-Seu golpe gera um grande impacto",
            "-Jogando Guts contra a muralha com força colossal - pedra e poeira explodem, formando um buraco profundo.",
            "-Guts cai, respirando com dificuldade, a visão tremendo. Um zumbido sanguíneo preenche seus ouvidos. ",
            "-Ele tenta se erguer, escorado na espada, cuspindo sangue.E então ele a ouve em meio a poeira",
            "-A voz que corta o silêncio como uma sentença divina...",
            "'Eu sonhei por tanto tempo'",
            "'Minha carne, ouro opaco... e meu sangue, apodrecido.'",
            "'Corpos e mais corpos deixados em meu rastro...'",
            "'Enquanto eu esperava...o seu retorno.'",
            "'Ouça minhas palavras...'",
            "'Eu sou Malenia, Espada de Miquella'",
            "'E eu nunca conheci a derrota.'",
            "-Ela pisa na arena como uma divindade caída - pétalas escarlates dançam ao seu redor.",
            "-A podridão respira, viva, faminta. Sua katana brilha como um fragmento de lua tingido em sangue.",
            "-Guts cospe sangue no chão, o olho único inflando com ódio puro, animal. Ele se ergue.",
            "-Apesar das pernas tremerem, apesar da dor latejante atravessando seu corpo.",
            "-A Dragonslayer arrasta no chão.Seus músculos vibram como cordas de aço prestes a arrebentar.",
            "-Malenia apenas levanta a lâmina, postura impecável, serena - como alguém que já viu o fim do mundo e decidiu fazê-lo de novo.",
            "-O vento para.Pétalas flutuam.O sangue pinga...",
            "E então - nada mais existe além dos dois."
        });
    }

    @Override
    public int calcularDano(int roll) {
        if (roll <= 2) {
            System.out.println(this.nome + " erra o golpe com graça.");
            return 0;
        } else if (roll < 7) {
            System.out.println(this.nome + " acerta com precisão! Dano: 3");
            return 3;
        } else if (roll == 7) {
            System.out.println(this.nome + " desfere um golpe brutal! Dano: 4");
            return 4;
        } else {
            // Roll 8 (No dado de 8 lados do original isso era o 'else')
            System.out.println(">>> " + this.nome + " ACERTA AGARRÃO! Dano: 5 <<<");
            System.out.println(this.nome + " recupera vida ao sugar o sangue do inimigo!");
            
            int cura = 2;
            int novaVida = Math.min(this.atributos.getMaxVitalidade(), this.atributos.getVitalidade() + cura);
            this.atributos.setVitalidade(novaVida);
            System.out.println("[" + this.nome + " regenerou para " + novaVida + " HP]");
            
            return 5;
        }
    }
}