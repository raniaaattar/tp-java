import java.util.Scanner;

public class Collatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez un nombre : ");
        long n = sc.nextLong();

        if (n <= 0) {
            System.out.println("Le nombre doit être positif");
            return;
        }

        int etapes = 0;

        while (n != 1) {
            System.out.print(n + " ");
            if (n % 2 == 0) {
                n /= 2;
            } else {
                n = 3 * n + 1;
            }
            etapes++;
        }
        System.out.println(n);
        System.out.println("Nombre d'étapes : " + etapes);
    }
}
