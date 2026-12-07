package blackjack;

import java.util.ArrayList;
import java.util.List;

import blackjackInterface.*;

public class MotoreDiGioco {
    private Sabot sabot;
    private Giocatore giocatore;
    private Banco banco = new BancoImpl();
    private BlackjackView view; 

    public MotoreDiGioco(int numeroMazzi, int sogliaRimischio, double saldoIniziale, BlackjackView view) {
    this.sabot = new SabotImpl(numeroMazzi, sogliaRimischio);
    this.giocatore = new GiocatoreImpl(saldoIniziale);
    this.view = view;
    }

    public void avviaSessione() {
    boolean continua = true;

    while (continua) {
          if (giocatore.getBanca().getSaldo() <= 0) {
             view.mostraMessaggio("Saldo insufficiente");
             break;
          }

          controllaRimischio();
          giocaManche();
            
          view.mostraMessaggio("Saldo disponibile: " + Double.toString(giocatore.getBanca().getSaldo()));
          if(giocatore.getBanca().getSaldo() > 0)
            continua = view.chiediContinua();
    }
    view.mostraMessaggio("Fine Sessione. Saldo finale: €" + giocatore.getBanca().getSaldo());
    }

    private void giocaManche() {
    giocatore.svuotaMani();
    banco.svuotaMano();

    // Puntata
    double importo = view.chiediImportoPuntata();
    Puntata puntataIniziale = giocatore.piazzaPuntata(importo);
    if (puntataIniziale == null) {
       view.mostraMessaggio("Saldo insufficiente!");
       return;
    }

    Mano manoIniziale = new ManoImpl();
    manoIniziale.setPuntata(puntataIniziale);
    giocatore.aggiungiMano(manoIniziale);

    // Distribuzione
    distribuisciCarteIniziali();

    // Turno giocatore
    turnoGiocatore();

    // Turno dealer
    if (!giocatore.isSballato()) {
       turnoBanco();
    }

    // Risoluzione
    risolviPuntate();
    }

    private void turnoGiocatore() {
    for (int i = 0; i < giocatore.getMani().size(); i++) {
        Mano manoCorrente = giocatore.getMani().get(i);
        giocaMano(manoCorrente);
    }
    }

    private void giocaMano(Mano mano) {
    boolean manoAttiva = true;
    boolean primaMossa = true;

    while (manoAttiva) {
          view.mostraMano("La tua mano", mano);

          if (mano.isBlackJack()) {
             view.mostraMessaggio("BLACKJACK!");
             break;
          }
          if (mano.isSballato()) {
             view.mostraMessaggio("Hai sballato!");
             break;
          }
          if (mano.getValoreMigliore() == 21) {
             break;
          }
            
          List<Mossa> mosse = getMosseDisponibili(mano, primaMossa);
          view.mostraMosseDisponibili(mosse);
          Mossa scelta = view.chiediMossa();

          if (!mosse.contains(scelta)) {
             view.mostraMessaggio("Mossa non valida.");
             continue;
          }

          switch (scelta) {
                 case HIT:
                     mano.aggiungiCarta(sabot.pesca());
                     primaMossa = false;
                     break;
                 case STAND:
                     manoAttiva = false;
                     break;
                 case RADDOPPIA:
                     gestisciDoppia(mano);
                     manoAttiva = false;
                     break;
                 case SPLIT:
                     gestisciDividi(mano);
                     // dopo lo split si continua con la prima mano
                     break;
        }
    }
    }

    private void turnoBanco() {
    view.mostraMessaggio("\nTurno del Banco:");
    view.mostraMano("Mano del Banco", banco.getMano());

    while (banco.deveChiedere()) {
          Carta pescata = sabot.pesca();
          view.mostraMessaggio("Il Banco pesca: " + pescata);
          banco.aggiungiCarta(pescata);
          view.mostraMano("Mano del Banco", banco.getMano());
    }

    if (banco.getMano().isSballato()) {
       view.mostraMessaggio("Il Banco sballa!");
    } else {
           view.mostraMessaggio("Il Banco si ferma.");
    }
    }

    private void risolviPuntate() {
    view.mostraMessaggio("\n=== Risultati ===");
    int valoreBanco = banco.getMano().getValoreMigliore();
    boolean bancoSballa = banco.getMano().isSballato();
    boolean bancoBJ = banco.getMano().isBlackJack();

    for (int i = 0; i < giocatore.getMani().size(); i++) {
        Mano mano = giocatore.getMani().get(i);
        Puntata puntata = mano.getPuntata();
        int valoreGiocatore = mano.getValoreMigliore();

        view.mostraMessaggio("Mano " + (i+1) + " (" + valoreGiocatore + "): ");

        if (mano.isSballato()) {
           view.mostraMessaggio("SCONFITTA (Sballato)");
        } else if (mano.isBlackJack() && !bancoBJ) {
                  view.mostraMessaggio("VITTORIA (Blackjack!)");
                  giocatore.getBanca().incrementa(puntata.getImporto() * 2.5);
        } else if (bancoSballa || valoreGiocatore > valoreBanco) {
                  view.mostraMessaggio("VITTORIA");
                  giocatore.getBanca().incrementa(puntata.getImporto() * 2);
        } else if (valoreGiocatore == valoreBanco) {
                  view.mostraMessaggio("PAREGGIO (Push)");
                  giocatore.getBanca().incrementa(puntata.getImporto());
        } else {
               view.mostraMessaggio("SCONFITTA");
        }
        puntata.segnaRisolta();
    }
    }

    private void controllaRimischio() {
    if (sabot.bisognoRimischio()) {
       view.mostraMessaggio("Rimescolamento carte....");
       sabot.mescola();
    }
    }

    private void distribuisciCarteIniziali() {
    Mano gioc = giocatore.getMani().get(0);
    gioc.aggiungiCarta(sabot.pesca());
    banco.aggiungiCarta(sabot.pesca());
    gioc.aggiungiCarta(sabot.pesca());
    banco.aggiungiCarta(sabot.pesca());

    view.mostraCartaBanco(banco.getCartaVisibile());
    }

    private List<Mossa> getMosseDisponibili(Mano mano, boolean primaMossa) {
    List<Mossa> mosse = new ArrayList<>();
    mosse.add(Mossa.HIT);
    mosse.add(Mossa.STAND);

     if (primaMossa) {
        if (giocatore.getBanca().puoPermettersi(mano.getPuntata().getImporto())) {
           mosse.add(Mossa.RADDOPPIA);
           if (mano.puoDividere()) {
              mosse.add(Mossa.SPLIT);
           }
        }
    }
    return mosse;
    }

    private void gestisciDoppia(Mano mano) {
    double importo = mano.getPuntata().getImporto();
    giocatore.getBanca().preleva(importo);
    mano.getPuntata().raddoppia();
    mano.aggiungiCarta(sabot.pesca());
    view.mostraMessaggio("Raddoppio! Pescata: " + mano.getCarte().get(mano.getCarte().size() - 1));
    }

    private void gestisciDividi(Mano mano) {
    double importo = mano.getPuntata().getImporto();
    giocatore.getBanca().preleva(importo);

    Carta cartaDaSpostare = mano.getCarte().remove(1);
    Mano nuovaMano = new ManoImpl();
    nuovaMano.setPuntata(new PuntataImpl(importo));
    nuovaMano.aggiungiCarta(cartaDaSpostare);
    nuovaMano.aggiungiCarta(sabot.pesca());

    mano.aggiungiCarta(sabot.pesca());
    giocatore.aggiungiMano(nuovaMano);
    view.mostraMessaggio("Mano divisa in due!");
    }
}