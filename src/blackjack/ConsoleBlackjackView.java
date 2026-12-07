package blackjack;

import java.util.List;
import java.util.Scanner;

import blackjackInterface.*;

public class ConsoleBlackjackView implements BlackjackView {
	    private Scanner scanner = new Scanner(System.in);

	    public void mostraMessaggio(String msg) {
	    System.out.println(msg);
	    }


	    public void mostraMano(String descrizione, Mano mano) {
	    System.out.println(descrizione + ": " + mano.getCarte() + " (Valore: " + mano.getValoreMigliore() + ")");
	    }


	    public void mostraCartaBanco(Carta carta) {
	    System.out.println("Carta scoperta del banco: " + carta);
	    }

	    public void mostraMosseDisponibili(List<Mossa> mosse) {
	    System.out.println("Mosse disponibili: " + mosse);
	    }

	    public Mossa chiediMossa() {
	    while (true) {
	          System.out.print("Scegli mossa: ");
	          String input = scanner.next().toUpperCase();
	          try {
	              return Mossa.valueOf(input);
	          } catch (IllegalArgumentException e) {
	              System.out.println("Input non valido. Riprova.");
	          }
	    }
	    }

	    public double chiediImportoPuntata() {
	    System.out.print("Inserisci l'importo della puntata: ");
	    return scanner.nextDouble();
	    }


	    public boolean chiediContinua() {
	    System.out.print("Vuoi continuare a giocare? (si/no): ");
	    return scanner.next().equalsIgnoreCase("si");
	    }
}
