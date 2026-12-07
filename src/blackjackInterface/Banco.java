package blackjackInterface;

public interface Banco {
Mano getMano();
void aggiungiCarta(Carta canta);
void svuotaMano();
boolean deveChiedere();
Carta getCartaVisibile();
}
