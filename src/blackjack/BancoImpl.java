package blackjack;

import blackjackInterface.*;

public class BancoImpl implements Banco {
   private Mano mano = new ManoImpl();
   
   public Mano getMano() {
   return mano;
   }
   
   public void aggiungiCarta(Carta canta) {
   mano.aggiungiCarta(canta);
   }
   
   public void svuotaMano() {
   mano.svuota();
   }
   
   public boolean deveChiedere() {
   int valore = mano.getValoreMigliore();
     
   if(valore < 17) 
     return true;
     if(valore == 17 && mano.isSoft())
       return true;
     else
       return false;
   }
   
   public Carta getCartaVisibile() {
   /*if (!mano.getCarte().isEmpty()) {
      return mano.getCarte().get(0);
   }
   return null;*/
   return mano.getCarte().stream()
              .findFirst()
              .orElse(null);
   }

}
