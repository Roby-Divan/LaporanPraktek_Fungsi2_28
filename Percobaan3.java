import java.util.Scanner;

public class Percobaan3 {
    static double hitungLab(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLab(saldo, tahun - 1));
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan saldo awal: ");
        int saldoAwal = input.nextInt();
        System.out.print("Lamanya investasi (Tahun): ");
        int tahun = input.nextInt();
        System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.print(hitungLab(saldoAwal, tahun));
        input.close();
    }
}
