package domaine;

import exception.ForbidenNameException;
import exception.NameAlreadyExistsException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Diplome {
    private String nom;
    private Date date;
    private int maxEtudiant;
    private TypeDiplome typeDiplome;
    private int maxUE;
    private List<Diplome> diplomes = new ArrayList<Diplome>();

    public Diplome(String nom,Date date,int maxEtudiant,TypeDiplome typeDiplome,int maxUE){
        for (ECommandeREPL commande : ECommandeREPL.values()) {
            if (commande.name().equals(nom)) {
                throw new ForbidenNameException(nom + " est déjà une commande REPL!");
            }
        }

        for (Diplome diplome : this.diplomes) {
            if (diplome.nom.equals(nom)) {
                throw new NameAlreadyExistsException(nom + " ce diplôme existe déjà !");
            }
        }

        this.nom=nom;
        this.date=date;
        this.maxEtudiant=maxEtudiant;
    }
}
