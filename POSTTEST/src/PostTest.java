import java.util.Scanner;

public class PostTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double saldo = 500000;
        int pilihan;

        System.out.println("Selamat Datang di ATM Sederhana");

        // Menggunakan do-while agar menu muncul minimal sekali
        do {
            System.out.println("\n--- ATM ANTI RIBA ---");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            pilihan = input.nextInt();

            // Mengevaluasi pilihan menu
            switch (pilihan) {
                case 1:
                    System.out.println("Saldo Anda saat ini: Rp " + saldo);
                    break;

                case 2:
                    System.out.print("Masukkan jumlah setoran: Rp ");
                    double setor = input.nextDouble();
                    saldo += setor; // Menambah saldo
                    System.out.println("Setoran berhasil! Saldo sekarang: Rp " + saldo);
                    break;

                case 3:
                    System.out.print("Masukkan jumlah penarikan: Rp ");
                    double tarik = input.nextDouble();
                    
                    // Validasi: Saldo minimal setelah penarikan adalah Rp 50.000
                    if (saldo - tarik < 50000) {
                        System.out.println("Gagal! Penarikan dibatalkan.");
                        System.out.println("Peringatan: Batas saldo minimal harus Rp 50.000.");
                    } else {
                        saldo -= tarik; // Mengurangi saldo
                        System.out.println("Penarikan berhasil! Sisa saldo: Rp " + saldo);
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan layanan kami. Sampai jumpa!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia. Silakan pilih 1-4.");
            }

        } while (pilihan != 4); // Loop berhenti jika user pilih 4

        input.close();
    }
}