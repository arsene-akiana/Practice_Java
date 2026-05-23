import java.util.Scanner; 
public class Jour
{ 
    public static void main(String[] args)
  { 
    System.out.print("Entrer un jour qui vous convient pour le RDV !\n"); 
    Scanner sc = new Scanner(System.in); 
    String jr = sc.nextLine(); 
    switch(jr){ 
        case "Lundi" : System.out.println("Lundi, y'a cours");
        break; 
        case "Mardi" : System.out.println("Mardi, y'a cours");
        break; 
        case "Mercredi" : System.out.println("Mercredi, y'a cours");
        break; 
        case "Jeudi" : System.out.println("Jeudi, y'a cours");
        break; 
        case "Vendredi" : System.out.println("Vendredi, y'a cours");
        break; 
        default :System.out.println("Là il faut negocier les weekends, pas de problèmes");
        break; 
    }
    sc.close();
 }
} 