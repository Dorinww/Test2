package Exercise13;

public class CardBancar extends MetodaPlata {
    // ÎNCAPSULARE: numărul cardului este privat și îl afișăm mascat
    private String numarCard;

    public CardBancar(String titular, double soldDisponibil, String numarCard) {
        super(titular, soldDisponibil);
        this.numarCard = numarCard;
    }

    public String getNumarCardMascat() {
        return "**** **** **** " + numarCard.substring(numarCard.length() - 4);
    }

    // POLIMORFISM: implementare specifică plății cu cardul (include un comision de 1%)
    @Override
    public void proceseazaPlata(double suma) {
        double comision = suma * 0.01;
        double total = suma + comision;

        System.out.println("[Card " + getNumarCardMascat() + "] Inițiere plată pentru " + getTitular() + "...");
        if (retrageBani(total)) {
            System.out.println("  -> Succes! S-au retras " + total + " lei (inclusiv comision 1%: " + comision + " lei).");
            System.out.println("  -> Sold rămas: " + getSoldDisponibil() + " lei\n");
        } else {
            System.out.println("  -> Eșec! Fonduri insuficiente pe card.\n");
        }
    }
}