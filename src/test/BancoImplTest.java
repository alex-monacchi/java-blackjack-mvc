package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import blackjack.*;

class BancoImplTest {
    private BancoImpl banco;

    @BeforeEach
    void setUp() {
        banco = new BancoImpl();
    }

    @Test
    void testChiedereConHard17() {
        // hard 17 (senza Asso o Asso contato come 1)
        banco.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.DIECI));
        banco.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.SETTE));
        assertFalse(banco.deveChiedere()); 
    }

    @Test
    void testChiedereConSoft17() {
        // soft 17 (Asso+6)
        banco.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.ASSO));
        banco.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.SEI));
        assertTrue(banco.deveChiedere()); // regola: hit su soft 17
    }

    @Test
    void testChiedereMeno17() {
        banco.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.DIECI));
        banco.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.CINQUE));
        assertTrue(banco.deveChiedere());
    }

    @Test
    void testChiedereSopra17() {
        banco.aggiungiCarta(new CartaImpl(Seme.CUORI, Valore.DIECI));
        banco.aggiungiCarta(new CartaImpl(Seme.PICCHE, Valore.OTTO));
        assertFalse(banco.deveChiedere());
    }
}
