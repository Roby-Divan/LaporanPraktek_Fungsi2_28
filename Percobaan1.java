public class Percobaan1 {

    public static int faktorialRekrusif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekrusif(n - 1));
        }
    }
    public static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = 0; i <= faktor; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }
    public static void main(String[] args) {
        System.out.println(faktorialRekrusif(4));
        System.out.println(faktorialIteratif(0));
        System.out.println(faktorialRekrusif(4));
        System.out.println(faktorialIteratif(1));
        System.out.println(faktorialRekrusif(4));
        System.out.println(faktorialIteratif(5));
    }
}