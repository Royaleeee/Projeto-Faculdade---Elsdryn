package src.personagens;

import src.Sistema.Atributos;

public abstract class Personagem {
    protected String nome;
    protected Atributos atributos;
    protected String[] mensagens;

    // Construtor completo para passar todos os atributos
    public Personagem(String nome, int vitalidade, int forca, int defesa, int velocidade, int magia, String[] mensagens) {
        this.nome = nome;
        this.atributos = new Atributos(vitalidade, forca, defesa, velocidade, magia);
        this.mensagens = mensagens;
    }

    public String getNome() { return nome; }
    public Atributos getAtributos() { return atributos; }
    public String[] getMensagens() { return mensagens; }

    public void resetVida() { 
        this.atributos.setVitalidade(this.atributos.getMaxVitalidade()); 
    }

    public boolean estaVivo() { 
        return this.atributos.getVitalidade() > 0; 
    }

    // Método padrão de dano (Maioria dos personagens: 2 normal, 3 crítico)
    // Pode ser sobrescrito por personagens especiais
    public int calcularDano(int roll) {
        if (roll <= 3) {
            System.out.println(this.nome + " errou o golpe!");
            return 0;
        } else if (roll < 8) {
            System.out.println(this.nome + " acertou! Dano: 3");
            return 3;
        } else {
            System.out.println(this.nome + " acertou um CRÍTICO! Dano: 4");
            return 4;
        }
    }
}