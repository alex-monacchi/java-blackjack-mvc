package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import blackjack.*;

class ManoImplTest {
	private ManoImpl mano;

    @BeforeEach
    void setUp() {
        mano = new ManoImpl();
    }

    @Test
    void testValoreSenzaAssi() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.DUE));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.KING)); 
        assertEquals(12, mano.getValoreMigliore());
    }

    @Test
    void testAssoCome11() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.SEI));
        assertEquals(17, mano.getValoreMigliore()); // 11+6 = 17
    }

    @Test
    void testAssoCome1() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.KING)); 
        mano.aggiungiCarta(new CartaImpl(Seme.QUADRI, Valore.CINQUE)); 
        // 11+10+5 = 26 -> l'Asso diventa 1 -> 1+10+5 = 16
        assertEquals(16, mano.getValoreMigliore());
    }

    @Test
    void testDueAssi() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.ASSO));
        mano.aggiungiCarta(new CartaImpl(Seme.QUADRI, Valore.NOVE));
        // 11+11+9 = 31 → due assi devono diventare 1 → 1+1+9 = 21
        assertEquals(21, mano.getValoreMigliore());
    }
    
    @Test
    void testIsSoftTrue() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.SEI));
        assertTrue(mano.isSoft()); // 17 con Asso=11
    }

    @Test
    void testIsSoftManoSenzaAssi() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.DUE));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.KING));
        assertFalse(mano.isSoft());
    }

    @Test
    void testIsSoftFalseAssoCome1() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.KING)); 
        mano.aggiungiCarta(new CartaImpl(Seme.QUADRI, Valore.SEI));
        // Asso dovrebbe essere 1 per restare ≤21 (1+10+6=17) ma la mano non è soft perché Asso non conta come 11
        assertFalse(mano.isSoft()); 
    }
    
    @Test
    void testIsBlackjack() {
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.KING));
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        assertTrue(mano.isBlackJack());
    }
    
    @Test
    void testNoBlackJack() {
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.CINQUE));
        mano.aggiungiCarta(new CartaImpl(Seme.QUADRI, Valore.SEI));
        assertFalse(mano.isBlackJack()); 
    }
    
    @Test
    void puoDividere() {
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.KING));
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.DIECI));
        assertTrue(mano.puoDividere());
    }
    
    @Test 
    void nonPuoDividere() {
        mano.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.NOVE));
        mano.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));	
        assertFalse(mano.puoDividere());
    }

}
