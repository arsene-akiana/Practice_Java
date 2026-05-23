/* pour la saisie au clavier on a 2 methodes
    BufferedReader -> synchrone
                      thread-safe
                      lecture de chaine de caracteres (strings) tout ce qui est saisie depuis le clavier (nombre, carecteres speciaux,...)
                      tampon de 8192 caracteres donc tant qu'on ne depasse pas ce nombre dans notre chaine alors on cree pas un 2ieme tampon dans la memoire
                      
    Methode pour lire les chaine de caracteres 
     -read() : lire un caractere
     -readLine() : lire une chaine
     -skip(N) : ignore N caracteres
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class App
{
    public static void main(String[] args) throws Exception // throws Exception pour dire que static main peut lever une exception
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        /* 
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); // idem pour tout mettre sur une seule ligne
        */

        System.out.println("Comment t'appelles-tu ? ");
        String name = br.readLine();

        System.out.println("Tu es " + name);

    }
}