package src.Sistema;

import java.util.LinkedHashMap; // Preserva a ordem de inserção
import java.util.Map; //define como as coisas devem ser acessadas.
import java.util.Scanner;
import src.personagens.Artorias;
import src.personagens.Guts;
import src.personagens.Malenia;
import src.personagens.Maria;
import src.personagens.Personagem;
import src.personagens.Pinocchio;
import src.personagens.Vyke;

public class Jogo {
    private Scanner scan = new Scanner(System.in);
    private Map<String, Personagem> personagens = new LinkedHashMap<>();
    private Personagem heroi; // Referência ao Guts
    private double publicoGlobal = 100.0;

    public Jogo() {
        // Instancia todos
        heroi = new Guts();
        personagens.put("Guts", heroi);
        personagens.put("Pinocchio", new Pinocchio());
        personagens.put("Vyke", new Vyke());
        personagens.put("Maria", new Maria());
        personagens.put("Artorias", new Artorias());
        personagens.put("Malenia", new Malenia());
    }

    public void iniciar() {
        // --- INTRO ---
        imprimirTexto(new String[] {
                "-Há muito tempo, Elysdrin era um reino de ouro e glória",
                "-Heróis caminhavam como lendas vivas",
                "-Deuses observavam, e os reinos floresciam sob sua luz",
                "-Mas tudo que cresce demais se corrompe",
                "-E em Elysdrin, a queda começou em silêncio",
                "..."
        });

        System.out.println("\n=== TUTORIAL ===");
        System.out.println("Use [W] para andar.");
        System.out.println("Use [E] para confirmar ações.");
        System.out.println("Use [Q] para recusar.");
        esperarEnter();

        // --- CENA 1: FLORESTA E FLECHAS ---
        cenaFloresta();

        // --- CENA 2: PINOCCHIO ---
        boolean venceuPinocchio = cenaPinocchio();

        // Recuperação pós-luta ou Devour Hope
        menuDevourHope();

        // --- CENA 3: VYKE ---
       cenaVyke();
       
        menuDevourHope();

        // --- CENA 4: ARENA (MARIA, ARTORIAS, MALENIA) ---
        cenaArena();

        System.out.println("\n=== FIM DA DEMONSTRAÇÃO ===");
        scan.close();
    }

    // --- CENAS E LÓGICA ---

    private void cenaFloresta() {
        while (true) {
            System.out.println("\nSUA ARMADURA COMEÇA A SUSSURRAR PARA VOCÊ CONTINUAR AVANÇANDO...");
            System.out.println("<<Pressione [W] para andar para frente>>");
            String movimento = scan.nextLine().trim().toUpperCase();

            if (movimento.equals("W")) {
                System.out
                        .println("\nCAMINHANDO PARA FRENTE VOCÊ ATRAVESSA A FLORESTA A QUAL MATOU UM GRUPO DE HOMENS");

                // CENA 2 (Entrada obrigatória na cidade)
                System.out.println("\nA SUA FRENTE TEM UMA CIDADE TOTALMENTE DESTRUÍDA, COM RUÍNAS POR TODOS OS LADOS");
                System.out.println("VOCÊ DECIDE ENTRAR NA CIDADE - Kravelheim/Forja de Lamentos");

                System.out.println("\nA VOZ DA ARMADURA MURMURA DENTRO DE SUA MENTE:");
                System.out.println("-Sangue... sangue outra vez. Você nasceu para dilacerar.");
                System.out.println("\nVOCÊ IGNORA A IRONIA DA ARMADURA E CONTINUA ANDANDO EM LINHA RETA");

                String[] mensagensCena2 = {
                        "\n-Um estalo vindo pelo ar",
                        "-como uma cobra metálica vindo em sua direção",
                        "-THUNK",
                        "-Uma flecha se crava a dois centímetros de sua cabeça..."
                };

                for (String msg : mensagensCena2) {
                    System.out.println(msg);
                    System.out.println("<<Pressione Enter para continuar>>");
                    scan.nextLine();
                }

                // Continuar andando
                while (true) {
                    System.out.println("[W] PARA CONTINUAR ANDANDO");
                    String acao = scan.nextLine().trim().toUpperCase();

                    if (acao.equals("W")) {
                        System.out.println("\nVOCÊ DECIDE IGNORAR A FLECHA E CONTINUA ANDANDO PELA CIDADE DESTRUÍDA");

                        String[] mensagensCena2cont = {
                                "\n-Outra flecha corta o ar",
                                "-Dessa vez, bem na altura do peito..."
                        };

                        for (String msg : mensagensCena2cont) {
                            System.out.println(msg);
                            System.out.println("<<Pressione Enter para continuar>>");
                            scan.nextLine();
                        }

                        // AÇÃO: desviar
                        while (true) {
                            System.out.println("Pressione [S] para desviar.");
                            String desviar = scan.nextLine().trim().toUpperCase();
                            if (desviar.equals("S")) {
                                System.out.println(
                                        "\nVocê se esquiva no último segundo; a flecha passa raspando pelo seu ombro.");
                                break;
                            } else {
                                System.out.println("Entrada inválida. Pressione [S] para desviar.");
                            }
                        }

                        break; // Sai do loop do andar
                    } else {
                        System.out.println("Pressione [W] para continuar.");
                    }
                }
                break; // Sai do loop principal
            } else {
                System.out.println("Pressione [W] para continuar.");
            }
        }
    }

    private boolean cenaPinocchio() {
        imprimirTexto(personagens.get("Pinocchio").getMensagens());

        System.out.println("\n=== QUESTLINE SECUNDÁRIA: MATE PINOCCHIO ===");
        System.out.println("[E] PARA ACEITAR");
        System.out.println("[Q] PARA RECUSAR");

        while (true) {

            // MUDANÇA IMPORTANTE:
            // Usamos scan.next() em vez de nextLine().
            // O next() ignora os "Enters" fantasmas e trava até você digitar uma letra.
            String decisao = scan.next().trim().toUpperCase();
            scan.nextLine(); // Consome o "Enter" final para limpar o buffer para a próxima fase

            if (decisao.equals("E")) {
                System.out.println("\n<< VOCÊ ACEITOU O DESAFIO >>");

                heroi.resetVida();

                while (true) {
                    Batalha b = new Batalha(heroi, personagens.get("Pinocchio"), scan, false, 0);
                    b.iniciar();

                    if (heroi.estaVivo()) {
                        System.out.println("Pinocchio foi desmantelado.");
                        return true;
                    } else {
                        System.out.println("\nGuts caiu... (Checkpoint: Vida restaurada)");
                        heroi.resetVida();
                        System.out.println("Pressione Enter para tentar novamente.");
                        scan.nextLine();
                    }
                }

            } else if (decisao.equals("Q")) {
                System.out.println("\n<< VOCÊ RECUSOU O DESAFIO >>");
                return false;

            } else {
                System.out.println("Opção inválida! Digite apenas [E] ou [Q].");
                // O loop volta, mas o next() lá em cima vai segurar o spam
            }
        }
    }

    private void cenaVyke() {
        imprimirTexto(personagens.get("Vyke").getMensagens());
        System.out.println("\nVyke bloqueia o caminho. Não há opção de recusar.");

        while (true) {
            heroi.resetVida(); // Reseta vida antes da luta
            Batalha b = new Batalha(heroi, personagens.get("Vyke"), scan, false, 0);
            b.iniciar();

            if (heroi.estaVivo()) {
                System.out.println("Vyke cai, a chama em seus olhos se apaga.");
                publicoGlobal = b.getPublicoFinal();
                break;
            } else {
                System.out.println("A loucura te consumiu. Tentar novamente? (Enter)");
                scan.nextLine();
            }
        }
    }

    private void cenaArena() {
        publicoGlobal = 100.0;// Força o público a ser 100 quando entra na Arena
        System.out.println("\n=== A ARENA DA SOBERANIA DIVINA ===");
        System.out.println("Milhares de deuses e nobres assistem nas arquibancadas.");

        // LUTA 1: MARIA
        imprimirTexto(personagens.get("Maria").getMensagens());
        executarLutaArena(personagens.get("Maria"));
        menuDevourHope();

        // LUTA 2: ARTORIAS
        imprimirTexto(personagens.get("Artorias").getMensagens());
        executarLutaArena(personagens.get("Artorias"));
        menuDevourHope();

        // LUTA 3: MALENIA
        imprimirTexto(personagens.get("Malenia").getMensagens());
        System.out.println("Malenia: 'Eu sonhei por tanto tempo...'");
        executarLutaArena(personagens.get("Malenia"));

        // Final
        System.out.println("\nCom Malenia derrotada, o coliseu fica em silêncio.");
        System.out.println("Guts aponta a espada para os deuses.");
        System.out.println("A verdadeira guerra começa agora.");
    }

    private void executarLutaArena(Personagem chefe) {
        while (true) {
            // Se o herói morreu na luta anterior e está tentando de novo, reseta a vida
            if (!heroi.estaVivo())
                heroi.resetVida();

            Batalha b = new Batalha(heroi, chefe, scan, true, publicoGlobal); // true = tem publico
            b.iniciar();

            if (heroi.estaVivo()) {
                publicoGlobal = b.getPublicoFinal();
                 // SE VENCEU A MALENIA: Roda o Final Verdadeiro e fecha o jogo
                if (chefe instanceof Malenia) {
                    cenaVitoriaMalenia();
                    System.exit(0); // Encerra o programa com chave de ouro
                }
                break; // Sai do loop da luta e segue o jogo
            } else {
                if (chefe instanceof Malenia) {
                    cenaMorteMalenia();
                }
                // --- LOOP DE VALIDAÇÃO DA ESCOLHA (NOVO) ---
                while (true) {
                    if (chefe instanceof Malenia) {
                        System.out.println("\nEssa visão do futuro foi terrível... Aceitar a derrota? [E] Não / [Q] Sim)");
                    } else {
                    System.out.println("\nA multidão ri da sua morte. Deseja Renascer? [E] Sim / [Q] Não");
                    }
                    String renascer = scan.nextLine().trim();

                    if (renascer.equalsIgnoreCase("E")) {
                        System.out.println("<<CHECKPOINT - Voltando ao início da batalha>>");
                        heroi.resetVida(); // Reseta vida para a próxima tentativa
                        break; // Sai do loop de validação e volta para o 'while' da luta

                    } else if (renascer.equalsIgnoreCase("Q") || renascer.equalsIgnoreCase("E")) {
                        System.out.println("Você aceitou seu destino. Game Over.");
                        System.exit(0); // Fecha o jogo

                    } else {
                        System.out.println("Resposta inválida! Digite apenas [E] ou [Q].");
                        // O loop 'while' interno continua rodando aqui
                    }
                }

            }
        }
    }

    private void menuDevourHope() {
        if (!heroi.estaVivo())
            return; // Se ta morto não usa

        while (true) {
            System.out.println("\nVida atual: " + heroi.getAtributos().getVitalidade() + "/"
                    + heroi.getAtributos().getMaxVitalidade());
            System.out.println("USAR DEVOUR HOPE? (Skill Ability - Recuperação De Vida)");
            System.out.println("[E] Usar / [Q] Não usar");
            String op = scan.nextLine().trim().toUpperCase();


            if (op.equals("E")) {
                heroi.resetVida();
                System.out.println("A armadura toma o controle devorando os restos de seu oponente");
                break;
            } else if (op.equals("Q")) {
                System.out.println("Guts resiste sobre a ambição de sua armadura.");
                break;
            }
        }
    }
    private void cenaVitoriaMalenia() {
        imprimirTexto(new String[]{
                //Final verdadeiro de vitória para Malenia
            
            "\nO corpo de Malenia finalmente tombou.",
            "As pétalas escarlates que antes acompanhavam sua dança de morte agora flutuavam fracas, caindo ao redor de Guts como neve sanguínea.",
            "Por um instante, o coliseu - antes ensurdecido por gritos divinos - ficou mudo.",
            "Nem o vento ousava soprar.",
            "...",
            "Malenia, ajoelhada, ainda segurava sua espada.",
            "A postura era de quem não aceita cair, mesmo ao fim.",
            "O brilho dourado da armadura se apagava aos poucos, como o último suspiro de um sol moribundo.",
            "Ela ergueu a cabeça, encarando Guts com olhos que não suplicavam - concediam respeito.",
            "Numa voz frágil, mas inquebrável, ela sussurrou suas últimas palavras:",
            "\n'Derrote os deuses'",
            "...",
            "E então, sem som, sem dor, seu corpo se desfez.",
            "Pétalas vermelhas se ergueram do chão, rodopiando gentilmente ao redor de Guts, tocando sua pele como uma bênção silenciosa.",
            "Não restou carne, nem sangue - apenas memória e flores, que logo desapareceram no ar.",
            "...",
            "Guts permaneceu ali, imóvel, respirando pesado.",
            "Não havia triunfo em seu rosto - apenas fúria silenciosa e uma rara sombra de respeito.",
            "Então ergueu sua espada, agora manchada com o sangue de semideuses, monstros e mártires, apontando-a para o céu maldito.",
            "...",
            "Os deuses, antes em júbilo, agora estavam em silêncio absoluto.",
            "Não havia riso. Não havia voz.",
            "Apenas a tensão de entidades que, pela primeira vez, duvidavam.",
            "O chão tremeu. As nuvens se abriram em fúria.",
            "As arquibancadas começaram a ruir, o palco divino desmoronando sem espetáculo para sustentar.",
            "E enquanto tudo caía, Guts caminhou para frente - passo após passo firme e cruel...",
            "Indo em direção ao desconhecido, não como gladiador preso… mas como a execução final dos deuses.",
            "\nO espetáculo acabou.",
            "A guerra contra o divino havia começado.",
            "\n=== FIM DO PRÓLOGO. INÍCIO DO MASSACRE. ==="
        });
    }

    private void cenaMorteMalenia() {
        imprimirTexto(new String[] {
             //Final alternativo de morte para Malenia

                "\nGuts tombou de joelhos, a armadura rachada, o sangue escorrendo grosso pelo metal.",
                "Sua respiração era um rugido engasgado - raiva, dor, e orgulho quebrado.",
                "...",
                "A última investida havia sido monstruosa… mas não foi o suficiente.",
                "Malenia permaneceu de pé.",
                "A lâmina ainda vibrava com o impacto, tremendo em sua mão.",
                "Seus olhos escarlates acompanharam o corpo do espadachim enquanto ele tombava.",
                "...",
                "Sem pressa, ela caminhou até ele.",
                "Guts tentou se erguer - uma, duas vezes - mas seu corpo já não respondia.",
                "Ela se abaixou, uma sombra dourada e carmesim envolvendo o guerreiro caído.",
                "\n>>> EXECUTANDO GUTS <<<",
                "...",
                "Depois, ela se levantou.",
                "Silêncio absoluto tomou o coliseu.",
                "Os deuses e nobres nas arquibancadas - antes celebrando - agora aguardavam resposta da sua campeã favorita.",
                "Malenia girou a lâmina, e seu pé avançou um passo.",
                "Não em direção a Guts - mas à arquibancada.",
                "Os aplausos e gritos morreram. O ar ficou pesado.",
                "...",
                "E ENTÃO, ELA ATACOU.",
                "Num piscar de olhos, pétalas escarlates explodiram pelo ar, como uma tempestade de sangue em flor.",
                "A arena tremeu. Gritos ecoaram.",
                "Carne e pedra se tornaram pó e névoa rubra.",
                "As arquibancadas lotadas - nobres, sacerdotes, profetas...",
                "...não existiam mais.",
                "Apenas silêncio, e o odor de podridão sagrada.",
                "...",
                "Quando tudo cessou, Malenia estava no centro da arena, pétalas caindo ao seu redor como neve infernal.",
                "Ela ergueu a cabeça para o céu.",
                "Os deuses - invisíveis, arrogantes, eternos - encaravam sua cria perfeita.",
                "Ela apontou a lâmina para o firmamento - não tremendo, não suplicando - condenando.",
                "\n'Malenia, sozinha no centro do mundo...'",
                "'Espada erguida, desafiando o divino.'",
                "\n=== FIM ==="
        });
    }

    private void imprimirTexto(String[] texto) {
        for (String t : texto) {
            System.out.println(t);
            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
            } // Pequena pausa dramática
        }
    }

    private void esperarEnter() {
        System.out.println("<< Pressione Enter para continuar >>");
        scan.nextLine();
    }
}