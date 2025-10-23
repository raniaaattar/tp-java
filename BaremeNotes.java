import java.util.Scanner;                   

public class BaremeNotes {                   
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 

        System.out.print("Entrez la note (0 à 20) : "); 
        double note = sc.nextDouble();                  

        if (note < 0 || note > 20) {          
            System.out.println("Note invalide !");  
        } else if (note >= 16) {              
            System.out.println("A");          
        } else if (note >= 14) {              
            System.out.println("B");          
        } else if (note >= 12) {              
            System.out.println("C");          
        } else if (note >= 10) {              
            System.out.println("D");          
        } else {                              
            System.out.println("F");          
        }
    }
}
