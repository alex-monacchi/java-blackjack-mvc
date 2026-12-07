package blackjackInterface;

import java.util.List;

import blackjack.CartaImpl;
import blackjack.ManoImpl;
import blackjack.Mossa;

public interface BlackjackView {
    void mostraMessaggio(String msg);
    void mostraMano(String descrizione, Mano mano);
    void mostraCartaBanco(Carta carta);
    void mostraMosseDisponibili(List<Mossa> mosse);
    Mossa chiediMossa();
    double chiediImportoPuntata();
    boolean chiediContinua();
}
