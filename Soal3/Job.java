import java.util.Scanner;



public class Job {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int gajiPenawaran = s.nextInt();
        String shiftPenawaran = s.next();
        int kJumlahMinimalPelamarEligible = s.nextInt();

        int nJumlahPelamar = s.nextInt();

        Pelamar[] pelamars = new Pelamar[nJumlahPelamar];
        for(int i=0; i<nJumlahPelamar; i++){
            pelamars[i] = new Pelamar(
                s.next(),
                s.nextInt(),
                s.next(),
                s.nextInt()
            );
        }

        int jumlahPendaftarEligible = 0;
        for(int i=0; i<nJumlahPelamar; i++){
            Pelamar p = pelamars[i];
            if(p.isEligible(gajiPenawaran)){
                jumlahPendaftarEligible++;
            }
        }

        if(jumlahPendaftarEligible<kJumlahMinimalPelamarEligible){
            System.out.printf("Pendaftar kurang cukup, jumlah pendaftar eligible: %d\n", jumlahPendaftarEligible);
            s.close();
            return;
        }
        

        System.out.printf("Pendaftar cukup, jumlah pendaftar eligible: %d\n", jumlahPendaftarEligible);
        
        double skorTertinggi = 0;
        for(int i=0; i<nJumlahPelamar; i++){
            Pelamar p = pelamars[i];
            double skor = p.hitungSkor(gajiPenawaran, shiftPenawaran);
            if(skor > skorTertinggi){
                skorTertinggi = skor;
            }
        }
        System.out.printf("Skor tertinggi: %.1f\n", skorTertinggi);

        s.close();
    }
} 

class Pelamar {
    private String nama;
    private int gajiMinimal;
    private String preferensiShift;
    private int tahunPengalaman;
    
    public Pelamar(String nama, int gajiMinimal, String preferensiShift, int tahunPengalaman){
        this.nama = nama;
        this.gajiMinimal = gajiMinimal;
        this.preferensiShift = preferensiShift;
        this.tahunPengalaman = tahunPengalaman;
    }
    // Method isEligible(int gaji): mengembalikan true jika gaji >= gajiMinimal, selain itu false. 
    boolean isEligible(int gaji) {
        return gaji >= this.gajiMinimal;
    }

    // Method hitungSkor(int gaji, String shift): mengembalikan skor pelamar dengan rumus:
    // ((gaji - gajiMinimal) / 1000) + tahunPengalaman * 2, ditambah 5 jika shift sama dengan preferensiShift. Jika berbeda, tidak ada tambahan dan tidak ada pengurangan.
    double hitungSkor(int gaji, String shift) {
        double skor = ((gaji - gajiMinimal) / 1000d) + tahunPengalaman * 2d;
        if(this.preferensiShift.equals(shift)){
            skor+=5;
        }
        return skor;
    }
}