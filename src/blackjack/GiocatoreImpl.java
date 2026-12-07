package blackjack;

import java.util.ArrayList;
import java.util.List;

import blackjackInterface.*;

public class GiocatoreImpl implements Giocatore{
   private List<Mano> mani = new ArrayList();  //per quando decide di dividere, dove avra' piu' mani
   private BancaImpl banca;
   
   public GiocatoreImpl(double saldoIniziale) {
   this.banca = new BancaImpl(saldoIniziale);
   }
   
   public List<Mano> getMani() {
   return mani;   
   }
   
   public void aggiungiMano(Mano mano) {
   mani.add(mano);
   }
   
   public void svuotaMani() {
   mani.clear();
   }
   
   public BancaImpl getBanca() {
   return banca; 
   }
   
   public PuntataImpl piazzaPuntata(double importo) {
   if(banca.puoPermettersi(importo)) {
	 banca.preleva(importo);
	 return new PuntataImpl(importo);
   }
   return null;
   }
   
   public void aggiungiCarta(int indiceMano, Carta carta) {
   mani.get(indiceMano).aggiungiCarta(carta);
   }
   
   //restituisce true se tutte le mani sono sballate 
   public boolean isSballato() {
   return mani.stream().allMatch(Mano::isSballato);	
   }
}
