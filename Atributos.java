package src.Sistema;

public class Atributos {
    private int vitalidade;
    private int maxVitalidade;
    private int forca;
    private int defesa;
    private int velocidade;
    private int magia;

    public Atributos(int vitalidade, int forca, int defesa, int velocidade, int magia) {
        this.vitalidade = vitalidade;
        this.maxVitalidade = vitalidade;
        this.forca = forca;
        this.defesa = defesa;
        this.velocidade = velocidade;
        this.magia = magia;
    }

    public int getVitalidade() { return vitalidade; }
    public void setVitalidade(int v) { this.vitalidade = v; }
    public int getMaxVitalidade() { return maxVitalidade; }
    public int getForca() { return forca; }
    public int getDefesa() { return defesa; }
    public int getVelocidade() { return velocidade; } // Usado para iniciativa
    public int getMagia() { return magia; }
}