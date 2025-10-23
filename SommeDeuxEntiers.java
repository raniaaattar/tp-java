import java.util.Scanner;   // ①

public class SommeDeuxEntiers {   // ②
    public static void main(String[] args) {   
        Scanner sc = new Scanner(System.in);   

        System.out.print("Entrez a : ");       
        int a = sc.nextInt();                  

        System.out.print("Entrez b : ");       
        int b = sc.nextInt();                  

        int somme = a + b;                     
        System.out.println("La somme = " + somme); 
    }
}
