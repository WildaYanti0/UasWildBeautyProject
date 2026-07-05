package wildbeauty;

import java.util.Scanner;

// [TAG: CLASS]
public class MainAksi {
    public static void main(String[] args) {
        // [TAG: ARRAY]
        BedakTabur[] daftarProduk = new BedakTabur[3];
        // [TAG: IO SEDERHANA]
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Sistem Inventaris WildBeauty ===");

        // [TAG: PERULANGAN]
        for (int i = 0; i < daftarProduk.length; i++) {
            // [TAG: ERROR HANDLING]
            try {
                System.out.println("\nInput Produk ke-" + (i + 1));
                System.out.print("Kode: ");
                String kode = scanner.nextLine();
                System.out.print("Nama: ");
                String nama = scanner.nextLine();
                System.out.print("Harga: ");
                double harga = Double.parseDouble(scanner.nextLine());
                System.out.print("Stok: ");
                int stok = Integer.parseInt(scanner.nextLine());
                System.out.print("Shade: ");
                String shade = scanner.nextLine();
                System.out.print("Finish Type: ");
                String finish = scanner.nextLine();

                // [TAG: OBJEK]
                daftarProduk[i] = new BedakTabur(kode, nama, harga, stok, shade, finish);
            } catch (NumberFormatException e) {
                System.out.println("Error: Harga dan Stok harus berupa angka!");
                i--; 
            }
        }

        System.out.println("\n=== Laporan Stok WildBeauty ===");
        // [TAG: PERULANGAN]
        for (BedakTabur p : daftarProduk) {
            p.tampilkanInfo();
            
            // [TAG: SELEKSI]
            if (p.getStok() < 5) {
                System.out.println("   -> Status: Segera Restock!");
            } else {
                System.out.println("   -> Status: Stok Aman");
            }
            System.out.println("------------------------------");
        }
        scanner.close();
    }
}