
import java.util.Scanner;

public class Percobaan2 {

    public static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * hitungPangkat(x, y - 1);
        }
    }

    public static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Bilangan yang dihitung: ");
        int bilangan = input.nextInt();
        System.out.print("Pangkat: ");
        int pangkat = input.nextInt();
        int hasilRekursif = hitungPangkat(bilangan, pangkat);
        int hasilIteratif = hitungPangkatIteratif(bilangan, pangkat);
        System.out.println("Hasil Rekursif: " + hasilRekursif);
        System.out.println("Hasil Iteratif: " + hasilIteratif);
        input.close();
    }
}
