public class Produk {
    protected String kode;
    protected String nama;
    protected double harga;
    protected int stok;
    
    public Produk(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }
    
    
    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
    
    public void kurangiStok(int jumlah) {
        if (jumlah <= stok) {
            this.stok -= jumlah;
        }
    }
    
    public boolean cekStok(int jumlah) {
        return stok >= jumlah;
    }
    
    
    public String toString() {
        return String.format("Kode: %s | Nama: %s | Harga: Rp%.0f | Stok: %d", 
                            kode, nama, harga, stok);
    }
}