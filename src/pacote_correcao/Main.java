package pacote_correcao;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== S — Single Responsibility =====");
        ReservaService reserva = new ReservaService();
        reserva.reservar("Quadra A");
        Notificador notif = new Notificador();
        notif.enviarEmail("Reserva confirmada!");

        System.out.println("\n===== O — Open/Closed =====");
        Forma[] formas = { new Quadrado(4), new Circulo(3) };
        for (Forma f : formas) {
            System.out.println("Area: " + f.calcularArea());
        }

        System.out.println("\n===== L — Liskov Substitution =====");
        Ave ave = new AveQueVoa();
        ave.comer();
        ((AveQueVoa) ave).voar();
        Ave pinguim = new Pinguim();
        pinguim.comer(); // funciona sem lançar exceção ✅

        System.out.println("\n===== I — Interface Segregation =====");
        Trabalhavel humano = new Humano();
        humano.trabalhar();
        ((Comivel) humano).comer();
        Trabalhavel robo = new Robo();
        robo.trabalhar(); // robo não come, e está correto ✅

        System.out.println("\n===== D — Dependency Inversion =====");
        Database db = new MySQLDatabase();
        PedidoService pedido = new PedidoService(db);
        pedido.salvar();
    }
}