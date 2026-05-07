public class ItemTransaksi {
    private Barang barang;
    private int jumlah;
    private double subtotal;
    
    public ItemTransaksi(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
        hitungSubtotal();
    }
    
    public void hitungSubtotal() {
        this.subtotal = barang.getHarga() * jumlah;
    }
    
    public Barang getBarang() {
        return barang;
    }
    
    public int getJumlah() {
        return jumlah;
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
        hitungSubtotal();
    }
    
    
    public String toString() {
        return String.format("  %s x %d = Rp%,.0f", 
                            barang.getNama(), jumlah, subtotal);
    }
}