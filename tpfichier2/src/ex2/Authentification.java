package ex2;

import java.io.*;

public class Authentification {
    public static void main(String[] args) throws IOException {

        BufferedReader clavier = new BufferedReader(
                new InputStreamReader(System.in)
        );

        System.out.print("entrez votre login : ");
        String login = clavier.readLine();

        System.out.print("entrez votre mot de passe : ");
        String motDePasse = clavier.readLine();

        BufferedReader br = new BufferedReader(
                new FileReader("c:\\fichiers\\ini.txt")
        );

        String ligne;
        boolean trouve = false;

        while ((ligne = br.readLine()) != null) {
            String[] parties = ligne.split(" ");
            if (parties[0].equals(login) && parties[1].equals(motDePasse)) {
                trouve = true;
                break;
            }
        }

        br.close();
        clavier.close();

        if (trouve) {
            System.out.println("Authentification reussie !");
        } else {
            System.out.println("PB Authentification !");
        }
    }
}