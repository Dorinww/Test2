package exercise8;

    public class Livrarea {
        public static void main(String[] args) {
            // PASUL 1: Cream fabrica si producem pufuletii
            System.out.println("=== PASUL 1: PRODUCTIA IN FABRICA ===");
            Fabrica fabrica = new Fabrica("Fabrica de Pufuleti");
            Pufulete cristinel = fabrica.creeazaPufulete("Cristinel");
            Pufulete cristinuta = fabrica.creeazaPufulete("Cristinuta");
            cristinel.arataLocatia();
            cristinuta.arataLocatia();

            // PASUL 2: Cream camionul si chemam pufuletii in el
            System.out.println("\n=== PASUL 2: INCARCAREA IN CAMION ===");
            Camion camion = new Camion("Camion-01");
            camion.cheamaInCamion(cristinel, cristinuta);
            cristinel.arataLocatia();
            cristinuta.arataLocatia();

            // PASUL 3: Chemam camionul la Chisinau, la cele 3 magazine
            System.out.println("\n=== PASUL 3: LIVRAREA IN CHISINAU ===");
            camion.mergeLaMagazin("Metro");
            camion.mergeLaMagazin("Nr1");
            camion.mergeLaMagazin("Linella");
        }
    }


