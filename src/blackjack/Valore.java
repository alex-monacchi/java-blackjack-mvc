package blackjack;

public enum Valore {
	    DUE(2),
	    TRE(3),
	    QUATTRO(4),
	    CINQUE(5),
	    SEI(6),
	    SETTE(7),
	    OTTO(8),
	    NOVE(9),
	    DIECI(10),
	    JACK(10),
	    QUEEN(10),
	    KING(10),
	    ASSO(11);

	    private int valore;

	    Valore(int valore) {
	    this.valore = valore;
        }

	    public int getValore() {
	    return valore; 
	    }
}
