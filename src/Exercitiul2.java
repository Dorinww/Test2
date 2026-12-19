import java.util.Scanner;

public class Exercitiul2 {

    static void main() {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Introdu un numar: ");

        int num = scanner.nextInt();
        if(num < 0)
            System.out.println("Negativ");
        else
            System.out.println("Pozitiv");

    }
}
