import java.util.Scanner;

public class Pretest3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Cek Kelayakan Donor Darah ===");

        System.out.print("Masukkan Usia (tahun): ");
        int usia = input.nextInt();

        System.out.print("Masukkan Berat Badan (kg): ");
        double beratBadan = input.nextDouble();

        System.out.print("Masukkan Kadar Hemoglobin (g/dL): ");
        double hb = input.nextDouble();

        System.out.println("\n--- Hasil Evaluasi ---");

        // Kriteria 1: Usia (Misal syarat: 17 - 65 tahun)
        if (usia >= 17 && usia <= 65) {
            
            // Kriteria 2: Berat Badan (Misal syarat: minimal 45 kg)
            if (beratBadan >= 45) {
                
                // Kriteria 3: Kadar Hemoglobin (Misal syarat: 12.5 - 17.0 g/dL)
                if (hb >= 12.5 && hb <= 17.0) {
                    System.out.println("Status: LAYAK menjadi donor darah.");
                } else {
                    System.out.println("Status: TIDAK LAYAK.");
                    System.out.println("Alasan: Kadar Hemoglobin tidak memenuhi syarat (Normal: 12.5 - 17.0 g/dL).");
                }
                
            } else {
                System.out.println("Status: TIDAK LAYAK.");
                System.out.println("Alasan: Berat badan kurang dari 45 kg.");
            }
            
        } else {
            System.out.println("Status: TIDAK LAYAK.");
            System.out.println("Alasan: Usia harus di antara 17 sampai 65 tahun.");
        }

        input.close();
    }
}