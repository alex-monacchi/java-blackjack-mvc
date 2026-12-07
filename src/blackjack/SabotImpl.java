package blackjack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import blackjackInterface.*;

public class SabotImpl implements Sabot{
   private LinkedList<Carta> carte = new LinkedList();
   private int numMazzi;
   private int sogliaRimischio;
   
   public SabotImpl(int numMazzi, int sogliaRimischio) {
	this.numMazzi = numMazzi;
	this.sogliaRimischio = sogliaRimischio;
	mescola();
   }
   
   public CartaImpl pesca() {
   return (CartaImpl) carte.pollFirst();   
   }
   
   public void mescola() {
   List<Carta> tutteLeCarte = new ArrayList<>();

	// Creazione dei mazzi
    for (int i = 0; i < numMazzi; i++) {
	   for (Seme seme : Seme.values()) {
	      for (Valore valore : Valore.values()) {
	          tutteLeCarte.add(new CartaImpl(seme, valore));
	      }
	   }
	}

	Collections.shuffle(tutteLeCarte);

	carte.clear();
	carte.addAll(tutteLeCarte);   
   }
   
   public int carteRimaste() {
   return carte.size();	   
   }
   
   public boolean bisognoRimischio() {
   return carteRimaste() <= sogliaRimischio;   
   }
   
}
