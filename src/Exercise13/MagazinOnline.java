package Exercise13;

public class MagazinOnline {
    // Metodă polimorfică: acceptă ORICE obiect care moștenește MetodaPlata
    public static void finalizeazaComanda(MetodaPlata metoda, double valoareComanda) {
        metoda.proceseazaPlata(valoareComanda);
    }

    public static void main(String[] args) {
        // Creăm un array de tipul părinte (MetodaPlata) care ține obiecte diferite
        MetodaPlata[] plati = {
                new CardBancar("Ion Popescu", 500.0, "4111222233334444"),
                new PayPal("Maria Ionescu", 150.0, "maria@example.com"),
                new PlataCash("Andrei Rusu", 300.0, "str. Ștefan cel Mare 10")
        };

        double pretProdus = 200.0;

        System.out.println("=== PROCESARE COMENZI (Preț produs: " + pretProdus + " lei) ===\n");

        // POLIMORFISM: apelăm aceeași metodă, dar fiecare obiect reacționează diferit!
        for (MetodaPlata plata : plati) {
            finalizeazaComanda(plata, pretProdus);
        }
    }
}