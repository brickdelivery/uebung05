package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 12345678;
        int digits = 0;
        int[] a = new int[9];

        int j = a.length-1;
        do {
            a[j] = n % 10;
            n /= 10;
            digits++;
            j--;
        } while (n > 0);

        // console output
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.print(digits);
    }
}
