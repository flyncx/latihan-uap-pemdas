import java.util.Scanner;

public class Soal1 {

    static int hitungSubtotal(int harga, int jumlah) {
        return harga*jumlah;
    }

    static int hitungDiskon(int subtotal) {
        double diskon = 0;
        if(subtotal>=100_000){
            diskon = 0.1d;
        }
        return (int) (subtotal*diskon);
    }

    static int hitungTotalBayar(int subtotal, int diskon) {
        return subtotal - diskon;
    }

    static int hitungKembalian(int uangBayar, int totalBayar) {
        return uangBayar - totalBayar;
    }

    static void cetakStruk(int subtotal, int diskon, int totalBayar, int kembalian) {
        System.out.printf("Subtotal: %d\n", subtotal);
        System.out.printf("Diskon: %d\n", diskon);
        System.out.printf("Total Bayar: %d\n", totalBayar);
        System.out.printf("Kembalian: %d\n", kembalian);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int harga = input.nextInt();
        int jumlah = input.nextInt();
        int uangBayar = input.nextInt();

        int subtotal = hitungSubtotal(harga, jumlah);
        int diskon = hitungDiskon(subtotal);
        int totalBayar = hitungTotalBayar(subtotal, diskon);
        int kembalian = hitungKembalian(uangBayar, totalBayar);

        cetakStruk(subtotal, diskon, totalBayar, kembalian);
        input.close();
    }
}