public class Exercise6 {
    static void main() {

        String prop = "Aseara am plecat in oras si mam intors tarziu acasa";
        int PrimulM = prop.indexOf('m');
        int UltimulM = prop.lastIndexOf('m');

    if(PrimulM != -1) {
        System.out.println("Propozitia: " + prop);
        System.out.println("Primul m: " + PrimulM);
        System.out.println("Ultimul m: " + UltimulM);
    }else
        System.out.println("Litera m nu este prezenta in propozitie");

    }
}
