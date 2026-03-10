public class Latihan3 {
    public static void main(String[] args) {
        System.out.println("Deret angka (tanpa kelipatan 3 atau 5):");

        for (int i = 1; i <= 50; i++) {
            // Cek kelipatan 3 ATAU 5
            if (i % 3 == 0 || i % 5 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
    }
}