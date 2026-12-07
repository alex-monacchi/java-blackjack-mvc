package blackjackInterface;

import java.util.List;

public interface Giocatore {
List<Mano> getMani();
void aggiungiMano(Mano mano);
void svuotaMani();
Banca getBanca();
Puntata piazzaPuntata(double importo);
void aggiungiCarta(int indiceMano, Carta carta);
boolean isSballato();
}
