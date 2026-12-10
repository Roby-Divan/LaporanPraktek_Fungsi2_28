
import java.util.Scanner;

public class tugas_1 {

    public static int rekursif(int n) {
        if (n == 0) {
            return 0;
        }
        return (2 * n) + rekursif(n - 1);
    }

    public static int iteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += 2 * i;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = input.nextInt();
        System.out.print("\nRekursif:\n");
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i);
            if (i < n) System.out.print(" + ");
        }
        System.out.println(" = " + rekursif(n));
        System.out.print("\nIteratif:\n");
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i);
            if (i < n) System.out.print(" + ");
        }
        System.out.println(" = " + iteratif(n));
        input.close();
    }
}
