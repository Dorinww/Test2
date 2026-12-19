package exercise8;

public class Pufulete {

    String nume;
    String locatie;

    public Pufulete(String nume){
        this.nume = nume;
        this.locatie = "Fabrica";
    }

    public void arataLocatia(){
        System.out.println( nume + " sunt acum la: " + locatie);
    }

}
