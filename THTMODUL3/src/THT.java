import java.util.Scanner;

public class THT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Stok Awal
        int stokVIP = 5;
        int stokFestival = 25;
        int stokTribune = 35;
        
        // Harga
        int hargaVIP = 1500000;
        int hargaFestival = 800000;
        int hargaTribune = 500000;

        boolean mesinMenyala = true;

        // Loop utama agar mesin selalu menyala
        while (mesinMenyala) {
            System.out.println("\n=== Universitas Pertamina SoundFest 2026 ===");
            System.out.println("Sisa Stok: VIP (" + stokVIP + "), Festival (" + stokFestival + "), Tribune (" + stokTribune + ")");
            System.out.println("1. Beli VIP (Min. 18 thn)");
            System.out.println("2. Beli Festival (Min. 15 thn)");
            System.out.println("3. Beli Tribune (Bebas Usia)");
            System.out.println("4. Matikan Mesin (Teknisi)");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();

            // Menu nomor 4 untuk mematikan mesin
            if (pilihan == 4) {
                System.out.println("Mematikan sistem...");
                mesinMenyala = false;
                break;
            }

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Menu tidak valid.");
                continue;
            }

            System.out.print("Masukkan jumlah tiket: ");
            int jumlahBeli = input.nextInt();

            // Inisialisasi variabel transaksi per kategori
            int stokTersedia = 0, hargaTiket = 0, minUsia = 0;
            String kategori = "";

            switch (pilihan) {
                case 1:
                    stokTersedia = stokVIP; hargaTiket = hargaVIP; minUsia = 18; kategori = "VIP";
                    break;
                case 2:
                    stokTersedia = stokFestival; hargaTiket = hargaFestival; minUsia = 15; kategori = "Festival";
                    break;
                case 3:
                    stokTersedia = stokTribune; hargaTiket = hargaTribune; minUsia = 0; kategori = "Tribune";
                    break;
            }

            // Cek persediaan sebelum lanjut
            if (jumlahBeli > stokTersedia) {
                System.out.println("Transaksi ditolak! Stok " + kategori + " tidak mencukupi.");
                continue; // Kembali ke Menu Utama
            }

            int tiketBerhasil = 0;
            boolean batalDarurat = false;

            // Proses input usia per tiket
            for (int i = 1; i <= jumlahBeli; i++) {
                int usia;
                
                // Loop untuk validasi usia logis 
                while (true) {
                    System.out.print("Masukkan usia untuk Tiket ke-" + i + " (Ketik -1 untuk Batal): ");
                    usia = input.nextInt();

                    if (usia == -1) {
                        batalDarurat = true;
                        break;
                    }

                    if (usia <= 0 || usia > 120) {
                        System.out.println("Usia tidak logis. Silakan masukkan kembali.");
                    } else {
                        break; // Keluar dari loop validasi jika usia masuk akal
                    }
                }

                if (batalDarurat) {
                    System.out.println("Pesanan dibatalkan sepenuhnya.");
                    break; 
                }

                // Cek syarat usia
                if (usia < minUsia) {
                    System.out.println("Tiket ke-" + i + " gagal: Usia tidak memenuhi syarat " + kategori);
                    continue; // Lewati penambahan harga dan pengurangan stok untuk tiket ini
                }

                // Jika lolos semua syarat
                tiketBerhasil++;
                System.out.println("Tiket ke-" + i + " berhasil diverifikasi.");
            }

            // Update stok dan cetak nota jika tidak batal darurat
            if (!batalDarurat && tiketBerhasil > 0) {
                int totalHarga = tiketBerhasil * hargaTiket;
                if (pilihan == 1) stokVIP -= tiketBerhasil;
                else if (pilihan == 2) stokFestival -= tiketBerhasil;
                else if (pilihan == 3) stokTribune -= tiketBerhasil;

                System.out.println("\n--- NOTA PEMBAYARAN ---");
                System.out.println("Kategori: " + kategori);
                System.out.println("Tiket Berhasil: " + tiketBerhasil);
                System.out.println("Total Tagihan: Rp " + totalHarga);
                System.out.println("-----------------------");
            } else if (!batalDarurat && tiketBerhasil == 0) {
                System.out.println("Tidak ada tiket yang berhasil diproses.");
            }
        }
        input.close();
    }
}