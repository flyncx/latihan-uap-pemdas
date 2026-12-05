import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        String nomorPlat = s.nextLine();
        String jenisKendaraan = s.nextLine();
        int waktuMasuk = s.nextInt();
        int waktuKeluar = s.nextInt();

        Kendaraan kendaraan = new Kendaraan(nomorPlat, jenisKendaraan, waktuMasuk);

        kendaraan.tampilkanInformasi();
        System.out.println();;
        kendaraan.keluar(waktuKeluar);
        System.out.println();;
        kendaraan.tampilkanInformasi();
        
    }
}

class Kendaraan {
    private String nomorPlat;
    private String jenisKendaraan;
    private int waktuMasuk;
    private String status; 
    private int biaya;

    public Kendaraan(
        String nomorPlat, String jenisKendaraan,
        int waktuMasuk
    ){
        this.biaya = 0;
        this.status = "PARKIR";
        this.nomorPlat = nomorPlat;
        this.jenisKendaraan = jenisKendaraan;
        this.waktuMasuk = waktuMasuk;
    }

    public void tampilkanInformasi(){
        System.out.printf("Informasi Kendaraan:\n");
        System.out.printf("Nomor Plat: %s\n", this.nomorPlat);
        System.out.printf("Jenis: %s\n", this.jenisKendaraan);
        System.out.printf("Waktu Masuk: %d\n", this.waktuMasuk);
        System.out.printf("Status: %s\n", this.status);
        System.out.printf("Biaya: Rp%d\n", this.biaya);
    }

    public void keluar(int waktuKeluar){
        if(!this.status.equals("PARKIR")) return;

        if(waktuMasuk >= waktuKeluar) return;

        int basePrice = 0;
        switch (this.jenisKendaraan) {
            case "MOBIL":
                basePrice = 5_000;
                break;
            case "MOTOR":
                basePrice = 2_000;
                break;
            case "TRUK":
                basePrice = 8_000;
                break;
            default:
                break;
        }

        int durasiJam = waktuKeluar - waktuMasuk;
        int biaya = durasiJam * basePrice;

        System.out.printf("Kendaraan %s berhasil keluar.\n", this.nomorPlat);
        System.out.printf("Durasi parkir: %d jam\n", durasiJam);
        System.out.printf("Biaya parkir: Rp%d\n", biaya);

        this.biaya = biaya;
        this.status = "KELUAR";
    }
}