import java.util.Scanner;

public class Exercise4 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduceti primul numar: ");
        int a = scanner.nextInt();

        System.out.println("Introduceti al doilea numar: ");
        int b = scanner.nextInt();

        System.out.println("Introduceti al treilea numar: ");
        int c = scanner.nextInt();

        if(a == b && b == c)
            System.out.println("Numerele sunt egale!");
        else if (a != b && b != c)
            System.out.println("Numerele sunt diferite!");
        else
            System.out.println("Numerele nu sunt nici egale nici diferite!");


    }
}
