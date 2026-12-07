package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import blackjack.*;

class GiocatoreImplTest {
    private GiocatoreImpl giocatore;

    @BeforeEach
    void setUp() {
        giocatore = new GiocatoreImpl(500.0);
    }

    @Test
    void testPiazzaPuntataRiuscita() {
        PuntataImpl p = giocatore.piazzaPuntata(100.0);
        assertNotNull(p);
        assertEquals(100.0, p.getImporto());
        assertEquals(400.0, giocatore.getBanca().getSaldo());
    }

    @Test
    void testPiazzaPuntataSaldoInsufficiente() {
        PuntataImpl p = giocatore.piazzaPuntata(600.0);
        assertNull(p);
        assertEquals(500.0, giocatore.getBanca().getSaldo());
    }


}
