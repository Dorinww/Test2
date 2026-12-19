package exercise8;

public class Fabrica {
    String nume;

    public Fabrica(String nume){
        this.nume = nume;
    }
    public Pufulete creeazaPufulete(String numePufulete){
        System.out.println(nume + "Sau produs pufuletii: " + numePufulete);
        return new Pufulete(numePufulete);
    }


}
