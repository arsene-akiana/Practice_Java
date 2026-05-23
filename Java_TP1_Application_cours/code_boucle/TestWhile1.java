import java.util.Scanner;

public class TestWhile1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Entrez un chiffre allant 0 à 9   ");
        int i = sc.nextInt();

        while(i != 10) {
            i++;
            if(i==7)
                break; // l'instruction qui permet d'arreter la boucle par force dès qu'on atteint 7
                System.out.println(i);
                
        }
        sc.close();
        System.out.println("Bravo !");
        
    }
}