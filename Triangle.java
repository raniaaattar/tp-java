import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez a : ");
        double a = sc.nextDouble();

        System.out.print("Entrez b : ");
        double b = sc.nextDouble();

        System.out.print("Entrez c : ");
        double c = sc.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Triangle équilatéral");
            } else if (a == b || a == c || b == c) {
                System.out.println("Triangle isocèle");
            } else {
                System.out.println("Triangle scalène");
            }
        } else {
            System.out.println("Triangle non valide");
        }
    }
}
