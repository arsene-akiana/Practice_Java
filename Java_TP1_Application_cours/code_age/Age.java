import java.util.Scanner;

public class Age {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Quel age avez-vous ? \n");
    int age = sc.nextInt();

    if(age < 0){
        System.out.println("N'importe quoi, c'est impossible !");
    }
    else if(age >= 18){
        System.out.println("Vous etes majeur !");
    }
    else if(age <= 12 && age >= 0){
        System.out.println("Vous etes un enfant !");
        if (age == 0){
            System.out.println("En plus un bebe nouveau ne !");
        }
    } 
    else{
        System.out.println("Vous etes adolescent(e)");
    }
    sc.close();
    }
}