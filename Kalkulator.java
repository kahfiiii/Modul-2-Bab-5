public class Kalkulator {

    // STATIC — penjumlahan dan pengurangan
    public static double penjumlahan(double a, double b) {
        return a + b;
    }

    public static double pengurangan(double a, double b) {
        return a - b;
    }

    // NON-STATIC — perkalian dan pembagian
    public double perkalian(double a, double b) {
        return a * b;
    }

    public double pembagian(double a, double b) {
        if (b == 0) {
            System.out.println("Error: pembagi tidak boleh nol!");
            return 0;
        }
        return a / b;
    }

    // NON-STATIC — menyederhanakan pecahan
    public void sederhana(int pembilang, int penyebut) {
        if (penyebut == 0) {
            System.out.println("Error: penyebut tidak boleh nol!");
            return;
        }
        int g = gcd(Math.abs(pembilang), Math.abs(penyebut));
        System.out.println("Pecahan sederhana : " + (pembilang / g) + "/" + (penyebut / g));
    }

    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return gcd(b, a % b);
        }
    }
}
