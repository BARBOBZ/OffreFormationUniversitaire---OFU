package domaine;

import exception.DegreeNotFoundException;
import exception.ForbidenNameException;
import exception.NameAlreadyExistsException;

import java.util.ArrayList;
import java.util.List;

public class Universite {
    private List<Diplome> diplomes = new ArrayList<>();

    public Universite() {}

    public void ajouterDiplome(String nom, int maxEtudiant, ETypeDiplome typeDiplome) {

        verfierDisponibiliteDuNom(nom);

        diplomes.add(new Diplome(nom, maxEtudiant, typeDiplome));
    }

    public void supprimerDiplome(String diplome) {
        diplomes.remove(trouver(diplome));
    }

    public void modifierDiplome(String ancienNom, String nouveauNom, int nbMaxEtu) {
        if (nbMaxEtu <= 0) {
            throw new IllegalArgumentException("Le nombre d'étudiant doit être positif, reçu : "+nbMaxEtu);
        }
        verfierDisponibiliteDuNom(nouveauNom);
        Diplome diplomeAModifier = trouver(ancienNom);
        diplomeAModifier.setNom(nouveauNom);
        diplomeAModifier.setMaxEtudiant(nbMaxEtu);
    }

    private Diplome trouver(String nom) {
        for (Diplome p : diplomes) {
            if (p.getNom().equals(nom)) {
                return p;
            }
        }
        throw new DegreeNotFoundException("Le diplôme "+ nom +" n'existe pas.");
    }

    public List<Diplome> getDiplomes() {
        return diplomes;
    }

    public void verfierDisponibiliteDuNom(String nom) {
        for (ECommandeREPL commande : ECommandeREPL.values()) {
            if (nom.equals(commande.name())){
                throw new ForbidenNameException(nom+ " est déjà une commande dédiée.");
            }
        }
        for (Diplome d : diplomes) {
            if (d.getNom().equals(nom)) {
                throw new NameAlreadyExistsException("Le diplôme "+nom+" existe déjà.");
            }
        }
    }

}
