import java.util.Scanner;

public class MainJaket {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Jaket j = new Jaket();

        System.out.print("Masukkan tipe jaket (A/B/C) : ");
        char tipe = sc.next().toUpperCase().charAt(0);

        System.out.print("Masukkan jumlah pembelian   : ");
        int jumlah = sc.nextInt();

        j.tampilInfo(tipe, jumlah);

        sc.close();
    }
}
