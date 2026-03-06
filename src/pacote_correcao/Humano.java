package pacote_correcao;
public class Humano implements Trabalhavel, Comivel {
    @Override public void trabalhar() { System.out.println("Humano trabalhando..."); }
    @Override public void comer() { System.out.println("Humano comendo..."); }
}