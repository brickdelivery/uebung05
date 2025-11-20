package p1;

public class P1_main {
    public static void main(String[] args) {
        int x=0;
        while ( x <= 10 ) {
            x = x + 1;
            System.out.println(x);
        }
        for  (int i = 0; i <= 10; i++) {
            System.out.println(i+1);
        }
        int j = 0;
        do {
            j++;
            System.out.println(j);
        } while(j<=10);
    }
}
