import java.util.Scanner;

public class TestWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Quelle est la capitale du Congo ? ");
        String saisie = sc.nextLine();

        while(!saisie.equals("Brazzaville")) {
             System.out.println(" Vous vous êtes trompé ! \n" + "Veuillez réessayez...");

             saisie = sc.nextLine();  
        }
        sc.close();
        System.out.println("Bravo !");
        
    }
}