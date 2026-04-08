public class Jaket {

    // Harga bersifat FINAL (konstanta) — tidak bisa diubah
    public static final double HARGA_A = 100000;
    public static final double HARGA_B = 125000;
    public static final double HARGA_C = 175000;

    public double hitungTotal(char tipe, int jumlah) {
        double harga;
        switch (tipe) {
            case 'A':
                if (jumlah > 100) {
                    harga = 95000;
                } else {
                    harga = HARGA_A;
                }
                break;
            case 'B':
                if (jumlah > 100) {
                    harga = 120000;
                } else {
                    harga = HARGA_B;
                }
                break;
            case 'C':
                if (jumlah > 100) {
                    harga = 160000;
                } else {
                    harga = HARGA_C;
                }
                break;
            default:
                System.out.println("Tipe jaket tidak valid! Pilih A, B, atau C.");
                return 0;
        }
        return harga * jumlah;
    }

    public void tampilInfo(char tipe, int jumlah) {
        boolean diskon = jumlah > 100;
        double total = hitungTotal(tipe, jumlah);

        System.out.println("=== CV. Labkomdas ===");
        System.out.println("Tipe Jaket   : " + tipe);
        System.out.println("Jumlah       : " + jumlah + " pcs");
        if (diskon) {
            System.out.println("Diskon       : Ya (pembelian > 100 pcs)");
        } else {
            System.out.println("Diskon       : Tidak");
        }
        System.out.println("Total Harga  : Rp " + String.format("%.0f", total));
    }
}
