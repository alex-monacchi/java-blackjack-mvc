package blackjackInterface;

public interface Banca {
void incrementa(double importo);
void preleva(double importo);
boolean puoPermettersi(double importo);
double getSaldo();
}
