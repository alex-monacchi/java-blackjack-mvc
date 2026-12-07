package blackjack;

import java.util.Scanner;

import blackjackInterface.BlackjackView;

public class Main {
    public static void main(String[] args) {
   	Scanner scanner = new Scanner(System.in);

    // Parametri: 6 Mazzi, rimescola quando rimangono 50 carte
   	System.out.print("Inserisci saldo iniziale: ");
    BlackjackView view = new ConsoleBlackjackView();
    MotoreDiGioco gioco = new MotoreDiGioco(6, 50, scanner.nextDouble(), view);
    gioco.avviaSessione();
    }
}