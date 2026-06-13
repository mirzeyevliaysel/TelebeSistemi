public class Main {

    public static void main(String[] args) {

        int planetNomresi = 3;

        switch (planetNomresi) {

            case 1:
                System.out.println("Planet: Merkuri");
                System.out.println("Fakt: Günəşə ən yaxın planet");
                break;

            case 2:
                System.out.println("Planet: Venera");
                System.out.println("Fakt: Ən isti planet, 465°C");
                break;

            case 3:
                System.out.println("Planet: Yer");
                System.out.println("Fakt: Həyatın olduğu yeganə planet");
                break;

            case 4:
                System.out.println("Planet: Mars");
                System.out.println("Fakt: Qırmızı planet");
                break;

            case 5:
                System.out.println("Planet: Yupiter");
                System.out.println("Fakt: Ən böyük planet");
                break;

            case 6:
                System.out.println("Planet: Saturn");
                System.out.println("Fakt: Halqaları ilə məşhurdur");
                break;

            case 7:
                System.out.println("Planet: Uran");
                System.out.println("Fakt: Yanı üstə fırlanan planet");
                break;

            case 8:
                System.out.println("Planet: Neptun");
                System.out.println("Fakt: Ən uzaq və ən soyuq planet");
                break;

            default:
                System.out.println("Xəta: Planet nömrəsi 1-8 arasında olmalıdır.");

        }

    }
}