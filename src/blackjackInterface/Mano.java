package blackjackInterface;

import java.util.List;

public interface Mano {
void aggiungiCarta(Carta canta);
List<Carta> getCarte();
int getValoreMigliore();
boolean isSoft();
boolean isBlackJack();
boolean isSballato();
boolean puoDividere();
Puntata getPuntata();
void setPuntata(Puntata puntata);
void svuota();
}
