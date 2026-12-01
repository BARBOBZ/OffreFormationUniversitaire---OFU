import domaine.Universite;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

// Sans argument : REPL. Avec un fichier en argument : exécute ses commandes.
public class Main {

    public static void main(String[] args) {
        Interpreteur interpreteur = new Interpreteur(new Universite());

        if(args.length > 0){
            executerFichier(interpreteur, args[0]);
        } else {
            repl(interpreteur);
        }
    }

    private static void repl(Interpreteur interpreteur) {
        Scanner clavier = new Scanner(System.in);
        System.out.print("> ");
        while(clavier.hasNextLine()){
            String ligne = clavier.nextLine();
            if(estExit(ligne)){
                return;
            }
            afficher(interpreteur.executer(ligne));
            System.out.print("> ");
        }
    }

    private static void executerFichier(Interpreteur interpreteur, String fichier) {
        try {
            for(String ligne : Files.readAllLines(Path.of(fichier))){
                if(estExit(ligne)){
                    return;
                }
                afficher(interpreteur.executer(ligne));
            }
        } catch (IOException e) {
            System.out.println("ERREUR : impossible de lire le fichier " + fichier);
        }
    }

    private static boolean estExit(String ligne) {
        return ligne.strip().equals("EXIT");
    }

    private static void afficher(String message) {
        if(!message.isEmpty()){
            System.out.println(message);
        }
    }
}
