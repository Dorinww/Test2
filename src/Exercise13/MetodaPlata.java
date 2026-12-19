package Exercise13;

public abstract class MetodaPlata {

    private String titular;
    private double soldDisponibil;

    public MetodaPlata(String titular, double soldDisponibil) {
        this.titular = titular;
        this.soldDisponibil = soldDisponibil >= 0 ? soldDisponibil : 0;
    }

    public String getTitular() {
        return titular;
    }

    public double getSoldDisponibil() {
        return soldDisponibil;
    }

    // Metodă protejată: doar clasele copil pot retrage bani, cu verificare de siguranță
    protected boolean retrageBani(double suma) {
        if (suma > 0 && suma <= soldDisponibil) {
            soldDisponibil -= suma;
            return true;
        }
        return false;
    }

    // Metodă abstractă pe care fiecare clasă copil o va implementa în felul ei (POLIMORFISM)
    public abstract void proceseazaPlata(double suma);
}

