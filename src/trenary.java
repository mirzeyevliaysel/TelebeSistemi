import java.util.Scanner;
public class trenary  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Yaşınızı daxil edin: ");
        int yas = sc.nextInt();

        String netice = (yas >= 18) ? "Səs verə bilər" : "Səs verə bilməz";

        System.out.println(netice);

        sc.close();
    }
}
