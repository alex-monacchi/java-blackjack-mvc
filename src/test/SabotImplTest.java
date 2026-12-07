package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import blackjack.*;

class SabotImplTest {
	 @Test
	    void testCarteRimasteDopoPesca() {
	        SabotImpl sabot = new SabotImpl(1, 10); // 1 mazzo = 52 carte
	        assertEquals(52, sabot.carteRimaste());
	        sabot.pesca();
	        assertEquals(51, sabot.carteRimaste());
	    }

	    @Test
	    void testBisognoRimischio() {
	        SabotImpl sabot = new SabotImpl(1, 5);
	        for (int i = 0; i < 47; i++) sabot.pesca(); // rimaste 5
	        assertTrue(sabot.bisognoRimischio());
	        sabot.pesca(); // rimaste 4
	        assertTrue(sabot.bisognoRimischio());
	    }

	    @Test
	    void testMescolaReset() {
	        SabotImpl sabot = new SabotImpl(1, 10);
	        sabot.pesca();
	        sabot.mescola();
	        assertEquals(52, sabot.carteRimaste());
	        assertNotNull(sabot.pesca());
	    }
}
