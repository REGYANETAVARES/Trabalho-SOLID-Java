package pacote_violacao;

// VIOLAÇÃO: O pinguim herda de Ave, mas não pode voar. 
// Se alguém chamar voar() num Pinguim, o programa vai falhar.
public class Pinguim extends Ave {
    @Override
    public void voar() {
        throw new UnsupportedOperationException("Pinguins não voam!");
    }
}