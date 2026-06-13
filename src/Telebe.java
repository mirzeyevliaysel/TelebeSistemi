public class Telebe {
    String ad;
    String soyad;
    int bal;
    char qiymet;
    boolean kecib;

    public Telebe(String ad, String soyad, int bal) {
        this.ad = ad;
        this.soyad = soyad;
        this.bal = bal;
    }
    public void calculateGrade() {
        if (bal >= 90) {
            qiymet = 'A';
            kecib = true;
        } else if (bal >= 80) {
            qiymet = 'B';
            kecib = true;
        } else if (bal >= 70) {
            qiymet = 'C';
            kecib = true;
        } else if (bal >= 60) {
            qiymet = 'D';
            kecib = true;
        } else {
            qiymet = 'F';
            kecib = false;
        }
    }
    public void displayInfo() {
        System.out.println("Ad: " + ad);
        System.out.println("Soyad: " + soyad);
        System.out.println("Bal: " + bal);
        System.out.println("Qiymət: " + qiymet);
        System.out.println("Keçib: " + kecib);
        System.out.println();
    }

    public static void main(String[] args) {

        Telebe s1 = new Telebe("Vasif", "Zeynalov", 98);
        Telebe s2 = new Telebe("Aysu", "Memmedova", 45);
        Telebe s3 = new Telebe("Seide", "Yehyazade", 80);

        s1.calculateGrade();
        s2.calculateGrade();
        s3.calculateGrade();

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }
}