package pacote_violacao;
public class Pinguim extends Ave {
    @Override
    public void voar() { throw new UnsupportedOperationException("Pinguins não voam!"); }
}
