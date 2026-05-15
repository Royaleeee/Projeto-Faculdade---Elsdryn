package src.Sistema;

public class Dado {
    private int lados;
    public Dado(int lados) { this.lados = lados; }
    public int roll() { return (int)(Math.random() * lados) + 1; }
}