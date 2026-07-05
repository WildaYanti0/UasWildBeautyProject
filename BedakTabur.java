package wildbeauty;

// [TAG: INHERITANCE]
public class BedakTabur extends Produk {
    private String shadeWarna;
    private String finishType;

    // [TAG: KONSTRUKTOR (SUPER)]
    public BedakTabur(String kodeProduk, String namaProduk, double harga, int stok, String shadeWarna, String finishType) {
        super(kodeProduk, namaProduk, harga, stok);
        this.shadeWarna = shadeWarna;
        this.finishType = finishType;
    }

    // [TAG: POLYMORPHISM (OVERRIDE)]
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("   -> Shade: " + shadeWarna + " | Finish: " + finishType);
    }
}