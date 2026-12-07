package blackjack;

import java.util.ArrayList;
import java.util.List;

import blackjackInterface.*;

public class ManoImpl implements Mano {
   private List<Carta> carte = new ArrayList();
   private Puntata puntata; 
   
   public void aggiungiCarta(Carta canta) {
   carte.add(canta);
   }
   
   public List<Carta> getCarte() {
   return carte;   
   }
   
   public int getValoreMigliore() {
   int somma = 0;
   int assi = 0;

   for (Carta c : carte) {
       somma += ((Valore) c.getValore()).getValore();
       if (c.getValore() == Valore.ASSO) {
          assi++;
       }
   }
   while (somma > 21 && assi > 0) {
         somma -= 10;
         assi--;
   }
   return somma;
   }
   
   //per regola soft 17 del banco
   public boolean isSoft() {
   int somma = 0;
   int assi = 0;
   for (Carta c : carte) {
       somma += ((Valore) c.getValore()).getValore();
       if (c.getValore() == Valore.ASSO) 
           assi++;
   }
   return somma <= 21 && assi > 0 && (somma - 10 * assi) <= 11;   
   }
   
   public boolean isBlackJack() {
   return carte.size() == 2 && getValoreMigliore() == 21;
   }
   
   public boolean isSballato() {
   return getValoreMigliore() > 21;
   }
   
   public boolean puoDividere() {
   if (carte.size() != 2) {
	  return false;
   }
   int valore1 = ((Valore) carte.get(0).getValore()).getValore();
   int valore2 = ((Valore) carte.get(1).getValore()).getValore();
   return valore1 == valore2;
   }
   
   public Puntata getPuntata() {
   return puntata;
   }

   public void setPuntata(Puntata puntata) {
   this.puntata = puntata;
   }

   public void svuota() {
   this.carte.clear();
   this.puntata = null;
   }
} 
