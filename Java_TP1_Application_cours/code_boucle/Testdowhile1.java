import java.util.Scanner;

public class TestdoWhile1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Entrez un chiffre allant 0 à 9   ");
        int i = sc.nextInt();
        do
        {
            i++;
            if(i==7)
                continue; // l'instruction qui permet d'arreter la boucle par force dès qu'on atteint 7 et revenir dans la boucle a l'iteration suivante
                System.out.println(i);
                
        }
        while(i != 10);
        sc.close();
        System.out.println("Bravo !");
        
    }
}