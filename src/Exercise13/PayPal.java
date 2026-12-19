package Exercise13;

public class PayPal extends MetodaPlata {
    private String email;

    public PayPal(String titular, double soldDisponibil, String email) {
        super(titular, soldDisponibil);
        this.email = email;
    }

    // POLIMORFISM: implementare specifică PayPal (fără comision, afișează emailul)
    @Override
    public void proceseazaPlata(double suma) {
        System.out.println("[PayPal: " + email + "] Procesare plată pentru " + getTitular() + "...");
        if (retrageBani(suma)) {
            System.out.println("  -> Succes! S-au transferat " + suma + " lei (comision 0%).");
            System.out.println("  -> Sold rămas: " + getSoldDisponibil() + " lei\n");
        } else {
            System.out.println("  -> Eșec! Sold PayPal insuficient.\n");
        }
    }
}