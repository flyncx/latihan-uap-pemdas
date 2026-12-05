package soal5;

public class Perpustakaan {
    private static Buku[] daftarBuku;
    private static int jumlahBuku;

    public static void init(int kapasitas){
        daftarBuku = new Buku[kapasitas];
        jumlahBuku = 0;
    }

    public static void tambahBuku(Buku buku){
        if(jumlahBuku==daftarBuku.length) return;

        daftarBuku[jumlahBuku] = buku;
        jumlahBuku++;
    }

    public static void cetakKatalog(){

        if(jumlahBuku == 0){
            System.out.println("Arsip perpustakaan kosong.");
            return;
        }

        System.out.println("=".repeat(73));
        System.out.printf(
            "%-8s | %-18s | %-6s | %-12s        | %-10s    \n", 
            "KODE", "JUDUL BUKU", "STOK",  "HARGA", "STATUS"
        );
        System.out.println("=".repeat(73));

        
        double totalKekayaan = 0;

        for(int i=0; i<jumlahBuku; i++){
            Buku buku = daftarBuku[i];
            totalKekayaan += buku.hitungTotalAset();
            System.out.printf(
                "%-8s | %-18s | %-6d | Rp%-10.2f        | %-10s    \n", 
                buku.getKode(), buku.getJudul(), buku.getStok(),  buku.getHarga(), buku.getStatus()
            );
        }
        System.out.println("=".repeat(73));


        

        System.out.printf("Total Nilai Aset Perpustakaan: Rp%.2f\n", totalKekayaan);
    }
    

}
