import java.util.Scanner;
import java.util.Locale;

public class Entrada {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        sc.useLocale(Locale.US);

        while (sc.hasNext()) {

            if (sc.hasNextInt()) {

                int a = sc.nextInt();

                System.out.println("Inteiro " + a);

            } else if (sc.hasNextDouble()) {

                double b = sc.nextDouble();

                System.out.println("Double " + b);

            } else {

                String c = sc.next();

                System.out.println("Texto " + c);
            }
        }

        sc.close();
    }
}