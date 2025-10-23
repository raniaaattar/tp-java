import java.util.Scanner;                     

public class Annee {                
    public static void main(String[] args) {  
        Scanner sc = new Scanner(System.in); 

        System.out.print("Entrez une année : "); 
        int annee = sc.nextInt();                

        if ((annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0)) { 
            System.out.println("Année bissextile"); 
        } else {                                  
            System.out.println("Année non bissextile"); 
        }
    }
}
