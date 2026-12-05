package soal5;

public class Buku {
    private String kode;
    private  String judul;
    private int stok;
    private double harga;
    
    public Buku(String kode, String judul, int stok, double harga){
        this.kode = kode;
        this.judul = judul;
        setStok(stok);
        setHarga(harga);
    }

    public String getKode(){ return this.kode;}
    public  String getJudul(){ return this.judul;}
    public int getStok(){ return this.stok;}
    public double getHarga(){ return this.harga;}

    public void setStok(int stokBaru){
        this.stok = stokBaru < 0 ? 0 : stokBaru;
    }

    public void setHarga(double hargaBaru){
        this.harga = hargaBaru < 0 ? 0.0 : hargaBaru;
    }

    public String getStatus(){
        if(this.getStok()==0){
            return "HABIS";
        }else if(0<this.getStok() && this.getStok()<=3){
            return "MENIPIS";
        }

        return "TERSEDIA";
    }

    public double hitungTotalAset(){
        return this.stok*harga;
    }


}   
