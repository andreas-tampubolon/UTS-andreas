public class Buku extends Barang {
    private String penulis;
    private String penerbit;
    
    public Buku(String id, String nama, double harga, int stok, 
                String penulis, String penerbit) {
        super(id, nama, harga, stok);
        this.penulis = penulis;
        this.penerbit = penerbit;
    }
    
    public String getPenulis() {
        return penulis;
    }
    
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    public String getPenerbit() {
        return penerbit;
    }
    
    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }
    
    public void tampilkanInfo() {
        System.out.println("=========================================");
        System.out.println("Jenis Barang : " + getJenis());
        System.out.println("ID Barang    : " + id);
        System.out.println("Nama Buku    : " + nama);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Penerbit     : " + penerbit);
        System.out.printf("Harga        : Rp%,.0f\n", harga);
        System.out.println("Stok         : " + stok);
        System.out.println("=========================================");
    }
    
    public String getJenis() {
        return "BUKU";
    }
    
    public String toString() {
        return String.format("[%s] %s - %s | Harga: Rp%,.0f | Stok: %d | Penulis: %s", 
                            getJenis(), id, nama, harga, stok, penulis);
    }
}