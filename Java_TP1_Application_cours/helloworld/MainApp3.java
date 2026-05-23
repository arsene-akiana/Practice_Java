public class MainApp3
{
    public static void main(String[] args){
        int age = 22;

        System.out.println("Tu as " + age + " ans"); // + is an operator used for concatenation

        boolean winner = true;
        System.out.println(winner);

        boolean success = !false;
        System.out.println(success);
        
        boolean echec = !true;
        System.out.println(echec);

        boolean compar = 22 < 60;
        System.out.println(compar);

        int nb1 = 1;
        int nb2 = nb1++; // post-incrementation nb2 = nb1 puis nb1 += 1
        System.out.println(nb1);
        System.out.println(nb2 + "\n");

        int nb3 = 1;
        int nb4 = ++nb3; // pre-incrementation nb3 += 1 puis nb4 = nb3
        System.out.println(nb3);
        System.out.println(nb4 + "\n");

        int nb5 = 1;
        int nb6 = nb5--; // post-decrementation nb6 = nb5 puis nb5 -= 1
        System.out.println(nb5);
        System.out.println(nb6 + "\n");

        int nb7 = 1;
        int nb8 = --nb7; // pre-decrementation nb7 -= 1 puis nb8 = nb7
        System.out.println(nb7);
        System.out.println(nb8);
    }
}

/*
== egal a 
=== egal et de meme type
!= different
*/
