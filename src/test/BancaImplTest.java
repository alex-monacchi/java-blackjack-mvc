package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Test;

import blackjack.BancaImpl;

public class BancaImplTest {
	private BancaImpl banca;

    @BeforeEach
    void setUp() {
        banca = new BancaImpl(100.0);
    }

    @Test
    void testSaldoIniziale() {
        assertEquals(100.0, banca.getSaldo());
    }

    @Test
    void testPrelievo() {
        banca.preleva(30.0);
        assertEquals(70.0, banca.getSaldo());
    }

    @Test
    void testIncrementa() {
        banca.incrementa(25.5);
        assertEquals(125.5, banca.getSaldo());
    }

    @Test
    void testPuoPermettersi() {
        assertTrue(banca.puoPermettersi(80.0));
        assertFalse(banca.puoPermettersi(120.0));
        assertTrue(banca.puoPermettersi(100.0)); 
    } 
}
