import java.util.Scanner;
    public class Ternaire {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("entrer la valeur x ") ; 
            int x = sc.nextInt();

            System.out.println("entrer la valeur y ") ; 
            int y = sc.nextInt();

            x = (y < 5) ? 4 * y : 2 * y;

            System.out.println("La nouvelle valeur de x est : " + x) ;
        sc.close() ;
    }
}

/* Le code précédent a pour équivalent : 
if (y < 5) 
x = 4 * y; 
else 
x = 2 * y; 
L’utilisation de cet opérateur évite d’utiliser les structures if et switch.*/