import java.util.Scanner;

public class Percobaan3 {
    static double hitungLab(double saldo, int tahun, double diskon) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + diskon/100) * hitungLab(saldo, tahun - 1, diskon));
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan saldo awal: ");
        int saldoAwal = input.nextInt();
        System.out.print("Lamanya investasi (Tahun): ");
        int tahun = input.nextInt();
        System.out.println("Masukkan Diskon: ");
        double diskon = input.nextInt();
        System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.print(hitungLab(saldoAwal, tahun, diskon));
        input.close();
    }
}
