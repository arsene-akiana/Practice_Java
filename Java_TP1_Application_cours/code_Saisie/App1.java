/* pour la saisie au clavier on a 2 methodes 
    Scanner  -> asynchrone
                not thread-safe
                lecture de donnees + parsing (pour certaines verification par rapport au type la donnee entré qui rend le calcul plus long) donc pour entrer des donnees qui seront utilises dans un calcul
                tampon de 1024 caracters 
Methode pour lire les differents types de donnes : 
     -nextLine()  : pour les donnees de type string
     -nextByte() 
     -nextChar() 
     -nextFloat() 
     -nextDouble() 
     -nextInt()  
     -nextBoolean() 
*/

import java.util.Scanner;


public class App1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Acceder a quel niveau ? ");
        int game_level = sc.nextInt();

        sc.nextLine();

        System.out.println("Payez le nombre de points qu'il faut ! ");
        int montant_level = sc.nextInt();

        System.out.println( "Vous avez payez  " + montant_level + " points " + "pour acceder au niveau " + game_level);

        sc.close(); // pour montrer la fin des saises
    }
}