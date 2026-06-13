import java.util.Scanner;
public class radius {
    public static double uzunluqHesabla(double r) {
        int pi = 3;
        return 2 * pi * r;
    }
    public static double saheHesabla(double r) {
        int pi = 3;
        return pi * Math.pow(r, 2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Radiusu daxil edin: ");
        double r = sc.nextDouble();
        double uzunluq = uzunluqHesabla(r);
        double sahe = saheHesabla(r);
        System.out.println("Çevrənin uzunluğu: " + uzunluq);
        System.out.println("Çevrənin sahəsi: " + sahe);
        sc.close();
    }
}