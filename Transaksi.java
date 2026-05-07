import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Transaksi {
    private String id;
    private String tanggal;
    private ArrayList<ItemTransaksi> items;
    private double totalBayar;
    
    public Transaksi(String id) {
        this.id = id;
        this.tanggal = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        this.items = new ArrayList<>();
        this.totalBayar = 0;
    }
    
    public boolean tambahItem(Barang barang, int jumlah) {
        if (barang.cekStok(jumlah)) {
            ItemTransaksi item = new ItemTransaksi(barang, jumlah);
            items.add(item);
            
        
            if (barang.kurangiStok(jumlah)) {
                hitungTotal();
                return true;
            }
        }
        return false;
    }
    
    public void hitungTotal() {
        totalBayar = 0;
        for (ItemTransaksi item : items) {
            totalBayar += item.getSubtotal();
        }
    }
    
    public void cetakStruk() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("              STRUK PEMBELIAN");
        System.out.println("=".repeat(55));
        System.out.println("ID Transaksi : " + id);
        System.out.println("Tanggal      : " + tanggal);
        System.out.println("-".repeat(55));
        System.out.println("Detail Pembelian:");
        
        for (ItemTransaksi item : items) {
            System.out.println(item);
        }
        
        System.out.println("-".repeat(55));
        System.out.printf("TOTAL BAYAR  : Rp%,.0f\n", totalBayar);
        System.out.println("=".repeat(55));
        System.out.println("     Terima kasih telah berbelanja!");
        System.out.println("=".repeat(55) + "\n");
    }
    
    // Getter methods
    public String getId() {
        return id;
    }
    
    public String getTanggal() {
        return tanggal;
    }
    
    public ArrayList<ItemTransaksi> getItems() {
        return items;
    }
    
    public double getTotalBayar() {
        return totalBayar;
    }
    
    public void tampilkanRingkasan() {
        System.out.printf("ID: %s | Tanggal: %s | Total: Rp%,.0f | %d item(s)\n", 
                         id, tanggal, totalBayar, items.size());
    }
}