package Exercise13;

public class PlataCash extends MetodaPlata {
    private String adresaLivrare;

    public PlataCash(String titular, double baniPregatiti, String adresaLivrare) {
        super(titular, baniPregatiti);
        this.adresaLivrare = adresaLivrare;
    }

    // POLIMORFISM: la ramburs nu se retrag bani imediat, ci se pregătește comanda pentru curier
    @Override
    public void proceseazaPlata(double suma) {
        System.out.println("[Ramburs / Cash] Comandă pentru " + getTitular() + " la adresa: " + adresaLivrare);
        if (getSoldDisponibil() >= suma) {
            System.out.println("  -> Succes! Clientul va achita " + suma + " lei curierului la livrare.\n");
        } else {
            System.out.println("  -> Atenție! Clientul nu are destui bani pregătiți (" + getSoldDisponibil() + " lei).\n");
        }
    }
}