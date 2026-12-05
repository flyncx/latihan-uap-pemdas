import java.util.Scanner;


public class Eldoria {
    public static void main(String[] args) {
        Scanner s =  new Scanner(System.in);
        int N = s.nextInt();
        
        int energiDasar = 0;
        for(int i=0; i<N; i++){
            int energiSatuan = s.nextInt();
            int jumlah = s.nextInt();
            int totalEnergi = hitungEnergiJenis(energiSatuan, jumlah);
            energiDasar += totalEnergi; 
        }

        int bonusEnergiResonans = hitungBonusResonansi(energiDasar);

        int totalEnergiAkhir = hitungEnergiAkhir(energiDasar, bonusEnergiResonans);

        cetakLaporanMana(energiDasar, bonusEnergiResonans, totalEnergiAkhir);

        s.close();
    }

    // mengembalikan total energi dari satu jenis kristal (energiSatuan * jumlah).
    static int hitungEnergiJenis(int energiSatuan, int jumlah){
        return energiSatuan * jumlah;
    }

    // mengembalikan bonus energi (energiDasar / 10 jika energiDasar >= 50000, atau 0 jika kurang).
    static int hitungBonusResonansi(int energiDasar){
        if(energiDasar < 50_000){
            return 0;
        }
        
        return (int)(energiDasar/10);
    }
    
    // mengembalikan total energi akhir (energiDasar + bonus).
    static int hitungEnergiAkhir(int energiDasar, int bonus){
        return energiDasar + bonus;
    }
    
    // mencetak laporan pengisian Inti Mana ke layar.
    static void cetakLaporanMana(int energiDasar, int bonus, int energiAkhir){
        System.out.printf("Energi Dasar: %d mana\n", energiDasar);
        System.out.printf("Bonus Resonansi: %d mana\n", bonus);
        System.out.printf("Total Energi Akhir: %d mana\n", energiAkhir);
    }
}
