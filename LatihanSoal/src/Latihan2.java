import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String pinBenar = "123456";
        int percobaan = 0;
        boolean berhasil = false;

        while (percobaan < 3) {
            System.out.print("Masukkan PIN Anda: ");
            String inputPin = input.next();
            percobaan++;

            if (inputPin.equals(pinBenar)) {
                berhasil = true;
                break; // Keluar dari loop jika PIN benar
            } else {
                System.out.println("PIN salah! Sisa percobaan: " + (3 - percobaan));
            }
        }

        if (berhasil) {
            System.out.println("Login Berhasil!");
        } else {
            System.out.println("Akun diblokir.");
        }
        input.close();
    }
}