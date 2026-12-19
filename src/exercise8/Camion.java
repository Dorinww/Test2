package exercise8;

public class Camion {
    String nume;
    Pufulete p1;
    Pufulete p2;

    public Camion(String nume) {
        this.nume = nume;
    }

    // 2 chemam pufuletii in camion
    public void cheamaInCamion(Pufulete primii, Pufulete doi) {
        this.p1 = primii;
        this.p2 = doi;

        p1.locatie = "Camion (" + nume + ")";
        p2.locatie = "Camion (" + nume + ")";

        System.out.println("[" + nume + "] Pufuletii " + p1.nume + " si " + p2.nume + " au urcat in camion.");
    }

    //3 chemam camionul la Chisinau, la magazine
    public void mergeLaMagazin(String numeMagazin) {
        System.out.println("\n[" + nume + " ] A ajuns in Chisinau, la magazinul " + numeMagazin + "!");

        p1.locatie = "Magazinul " + numeMagazin + " (Chisinau)";
        p2.locatie = "Magazinul " + numeMagazin + " (Chisinau)";

        p1.arataLocatia();
        p2.arataLocatia();
    }
}
