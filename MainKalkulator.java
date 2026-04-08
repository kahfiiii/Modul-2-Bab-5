import java.util.Scanner;

public class MainKalkulator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Kalkulator k = new Kalkulator();

        // Penjumlahan dan pengurangan menggunakan metode static
        System.out.print("Masukkan nilai 1 (penjumlahan) : ");
        double a = sc.nextDouble();
        System.out.print("Masukkan nilai 2 (penjumlahan) : ");
        double b = sc.nextDouble();
        System.out.println("Hasil penjumlahan  : " + Kalkulator.penjumlahan(a, b));

        System.out.print("Masukkan nilai 1 (pengurangan) : ");
        a = sc.nextDouble();
        System.out.print("Masukkan nilai 2 (pengurangan) : ");
        b = sc.nextDouble();
        System.out.println("Hasil pengurangan  : " + Kalkulator.pengurangan(a, b));

        // Perkalian dan pembagian menggunakan metode non-static
        System.out.print("Masukkan nilai 1 (perkalian) : ");
        a = sc.nextDouble();
        System.out.print("Masukkan nilai 2 (perkalian) : ");
        b = sc.nextDouble();
        System.out.println("Hasil perkalian    : " + k.perkalian(a, b));

        System.out.print("Masukkan nilai 1 (pembagian) : ");
        a = sc.nextDouble();
        System.out.print("Masukkan nilai 2 (pembagian) : ");
        b = sc.nextDouble();
        System.out.println("Hasil pembagian    : " + k.pembagian(a, b));

        // Menyederhanakan pecahan
        System.out.print("Masukkan pembilang : ");
        int p = sc.nextInt();
        System.out.print("Masukkan penyebut  : ");
        int q = sc.nextInt();
        k.sederhana(p, q);

        sc.close();
    }
}
