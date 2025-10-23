import java.util.Scanner;

public class TestPrimalite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez un nombre : ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println(n + " n'est pas premier");
            return;
        }

        boolean premier = true;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                premier = false;
                break;
            }
        }

        if (premier) {
            System.out.println(n + " est premier");
        } else {
            System.out.println(n + " n'est pas premier");
        }
    }
}
