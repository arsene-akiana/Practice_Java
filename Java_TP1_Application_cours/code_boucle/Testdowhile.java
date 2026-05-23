import java.util.Scanner;


public class Testdowhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String saisie;

        do {
                System.out.println("Quelle est la capitale du Congo ?");
                
                saisie = sc.nextLine();
                if(!saisie.equals("Brazzaville")){
                     System.out.println(" Vous vous êtes trompé ! indice ça comme par bra \n" + "Veuillez réessayez...");
                 }
            }
        while(!saisie.equals("Brazzaville"));
            sc.close();
            System.out.println("Bravo !");
    }
}