package exercise12;

public class Caine extends Animal {
    public void latra() {
        System.out.println(getNume() + " latra: ham ham");
    }

    public static void main(String[] args) {
        Caine c = new Caine();
        c.setNume("Rex");
        c.latra();
    }
}