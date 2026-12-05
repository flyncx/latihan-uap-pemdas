package soal5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int N = s.nextInt(); s.nextLine();
        
        Perpustakaan.init(N);

        for(int i=1; i<=N; i++){
            String kode = s.nextLine();
            String judul = s.nextLine();
            int stok = s.nextInt(); 
            double harga = Double.parseDouble(s.next()); //work around. scanner.nextDouble menerima "," sebagai sep desimal bukan "."
            s.nextLine();
            Buku buku = new Buku(kode, judul, stok, harga);
            Perpustakaan.tambahBuku(buku);
        }

        Perpustakaan.cetakKatalog();
        
    }    
}
