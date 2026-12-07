package blackjack;

import blackjackInterface.Carta;

public class CartaImpl implements Carta {
    private Enum seme;
	private Enum valore;
	
	public CartaImpl(Seme seme, Valore valore) {
	this.seme = seme;
	this.valore = valore;
	}
	
	public Enum getSeme() {
	return seme;
	}
	
	public Enum getValore() {
	return valore;
	}
	
	@Override
	public String toString() {
	return getValore() + " di " + getSeme();
	}
}
