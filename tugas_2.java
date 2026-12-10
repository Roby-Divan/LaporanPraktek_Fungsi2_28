
import java.util.Scanner;

public class tugas_2 {

    public static double diskon(double harga, int tahap, int nomor) {
        if (tahap == 0) {
            return harga;
        }
        harga = harga * 0.9;
        System.out.println("Tahap " + nomor + ": " + harga);
        return diskon(harga, tahap - 1, nomor + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double harga = input.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = input.nextInt();
        
        if (harga < 0 || tahap < 0) {
            System.out.println("Input tidak valid!");
        } else {
            System.out.println("\nHarga Awal: " + harga);
            double hasil = diskon(harga, tahap, 1);
            System.out.println("Harga Akhir: " + hasil);
        }
        input.close();
    }
}
