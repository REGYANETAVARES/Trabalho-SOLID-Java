package pacote_correcao;
public class PedidoService {
    private Database database;
    public PedidoService(Database db) { this.database = db; }
    public void salvar() { database.salvar(); }
}