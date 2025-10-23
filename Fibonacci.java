import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez k : ");
        int k = sc.nextInt();

        if (k <= 0) {
            System.out.println("k doit être positif");
            return;
        }

        long a = 0, b = 1;

        for (int i = 1; i <= k; i++) {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}
