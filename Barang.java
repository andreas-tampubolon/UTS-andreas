public abstract class Barang {
    protected String id;
    protected String nama;
    protected double harga;
    protected int stok;
    
    
    public Barang(String id, String nama, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }
    
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    public int getStok() {
        return stok;
    }
    
    public void setStok(int stok) {
        this.stok = stok;
    }
    
    
    public boolean kurangiStok(int jumlah) {
        if (jumlah <= stok && jumlah > 0) {
            this.stok -= jumlah;
            System.out.println("Stok berhasil dikurangi. Sisa stok: " + this.stok);
            return true;
        } else {
            System.out.println("Gagal mengurangi stok! Stok tersedia: " + this.stok + 
                             ", diminta: " + jumlah);
            return false;
        }
    }
    
    
    public abstract void tampilkanInfo();
    
    
    public abstract String getJenis();
    
    
    public boolean cekStok(int jumlah) {
        return stok >= jumlah;
    }
}