package pacote_violacao;
public class PedidoService {
    private MySQLDatabase db = new MySQLDatabase(); // Depende da classe concreta!
    public void salvarPedido() { db.salvar(); }
}
