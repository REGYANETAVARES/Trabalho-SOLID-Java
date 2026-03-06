package pacote_violacao;

public class CalculadoraArea {
    public double calcular(String tipo, double valor) {
        if (tipo.equals("quadrado")) return valor * valor;
        else if (tipo.equals("circulo")) return Math.PI * valor * valor;
        return 0;
    }
}
