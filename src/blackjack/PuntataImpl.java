package blackjack;

import blackjackInterface.Puntata;

public class PuntataImpl implements Puntata{
	
   private double importo;
   private boolean risolta;
   
   public PuntataImpl(double importo) {
   this.importo = importo;
   }
   
   public double getImporto() {
   return importo;
   }
  
   public void raddoppia() {
   importo = importo * 2;  
   }
   
   public void segnaRisolta() {
   risolta = true; 
   }
   
   public boolean isRisolta() {
   return risolta;
   }
 }
