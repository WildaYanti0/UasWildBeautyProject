package wildbeauty;

public class Produk {
    // [TAG: ATRIBUT]
    private String kodeProduk;
    private String namaProduk;
    private double harga;
    private int stok;

    // [TAG: KONSTRUKTOR]
    public Produk(String kodeProduk, String namaProduk, double harga, int stok) {
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
    }

    // [TAG: MUTATOR]
    public void setHarga(double harga) { this.harga = harga; }
    
    // [TAG: AKSESOR]
    public String getNamaProduk() { return namaProduk; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    // [TAG: ENKAPSULASI] 
    // Catatan: Atribut di atas semua 'private', ini adalah enkapsulasi.

    // [TAG: POLYMORPHISM] (Method Dasar)
    public void tampilkanInfo() {
        System.out.println("Kode: " + kodeProduk + " | Produk: " + namaProduk);
        System.out.println("   Harga: Rp" + harga + " | Stok: " + stok);
    }
}