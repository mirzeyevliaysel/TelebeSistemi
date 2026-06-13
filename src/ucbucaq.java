import java.util.Scanner;

public class ucbucaq {

    public static void ucbucaqYoxla(double a, double b, double c) {

        boolean mumkundur =
                Math.abs(b - c) < a && a < b + c &&
                        Math.abs(c - a) < b && b < c + a &&
                        Math.abs(a - b) < c && c < a + b;

        if (!mumkundur) {
            System.out.println("Bu tərəflərlə üçbucaq qurmaq mümkün deyil.");
            return;
        }

        System.out.println("Üçbucaq qurmaq mümkündür.");

        if (a == b && b == c) {
            System.out.println("Növ: Bərabərtərəfli üçbucaq");
        }

        else if (a == b || a == c || b == c) {
            System.out.println("Növ: Bərabəryanlı üçbucaq");
        }
        else if (a * a + b * b == c * c ||
                a * a + c * c == b * b ||
                b * b + c * c == a * a) {
            System.out.println("Növ: Düzbucaqlı üçbucaq");
        }

        else {
            System.out.println("Növ: Adi üçbucaq");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("a = ");
        double a = sc.nextDouble();

        System.out.print("b = ");
        double b = sc.nextDouble();

        System.out.print("c = ");
        double c = sc.nextDouble();

        ucbucaqYoxla(a, b, c);

        sc.close();
    }
}