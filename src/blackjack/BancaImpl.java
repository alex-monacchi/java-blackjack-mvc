package blackjack;

import blackjackInterface.Banca;

public class BancaImpl implements Banca {
   private double saldo;

   public BancaImpl(double saldo) {
   this.saldo = saldo;
   }
   
   public void incrementa(double importo) {
   saldo += importo;
   }
   
   public void preleva(double importo) {
   saldo -= importo;
   }
   
   public boolean puoPermettersi(double importo) {
   if(importo > saldo)
   return false;
   else 
   return true;
   }
   
   public double getSaldo() {
   return this.saldo;
   }
}
