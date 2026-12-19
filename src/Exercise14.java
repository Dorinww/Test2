// 1. Clasa proprie de eroare
class VarstaInvalidaException extends Exception {
    public VarstaInvalidaException(String mesaj) {
        super(mesaj);
    }
}

public class Exercise14 {

    // Metodă care verifică vârsta și ARUNCĂ eroarea noastră
    public static void verificaVarsta(int varsta) throws VarstaInvalidaException {
        if (varsta < 18) {
            throw new VarstaInvalidaException("Acces interzis! Trebuie să ai cel puțin 18 ani.");
        }
        System.out.println("Acces permis! Ai " + varsta + " ani.");
    }

    public static void main(String[] args) {
        // 2. Blocul TRY - CATCH
        try {
            verificaVarsta(20); // Merge fără eroare
            verificaVarsta(15); // Provoacă eroarea noastră!
        } catch (VarstaInvalidaException e) {
            System.out.println("Eroare prinsă și tratată: " + e.getMessage());
        } finally {
            System.out.println("Verificarea s-a încheiat.");
        }
    }
}
