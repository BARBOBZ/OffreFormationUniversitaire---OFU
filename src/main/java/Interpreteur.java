import domaine.ETypeDiplome;
import domaine.Universite;
import exception.CommandNotFoundException;

public class Interpreteur {

    private Universite universite;

    public Interpreteur(Universite universite) {
        this.universite = universite;
    }

    public String executer(String commande){

        String[] mots = commande.strip().split("\\s+");
        String resultat = "";
        try {
            switch (mots[0]) {
                case "CREATE":
                    resultat = executerCreer(mots[1], mots[2],ETypeDiplome.valueOf(mots[3].toUpperCase()), Integer.parseInt(mots[4]));
                    break;
                case "EDIT":
                    resultat = executerModifier(mots[1],mots[2],mots[3],Integer.parseInt(mots[4]));
                    break;
                default:
                    throw new CommandNotFoundException(mots[0] + " n'est pas une commande connue.");
            }
        } catch (CommandNotFoundException e) {
            return "ERREUR : " + e.getMessage();
        }
        return resultat;
    }

    private String executerCreer(String typeCreation, String nom, ETypeDiplome typeDiplome, int maxEtudiant){
        switch (typeCreation){
            case "DEGREE":
                universite.ajouterDiplome(nom,maxEtudiant, typeDiplome);
                return "OK : diplôme "+nom+" créé";
            default:
                throw new CommandNotFoundException(typeCreation + " n'est pas une commande connue.");
        }
    }

    private String executerModifier(String typeCreation, String ancienNom, String nouveauNom, int maxEtudiant){
        switch (typeCreation){
            case "DEGREE":
                universite.modifierDiplome(ancienNom,nouveauNom,maxEtudiant);
                return "OK : diplôme "+nouveauNom+" modifié correctement.";
            default:
                throw new CommandNotFoundException(typeCreation + " n'est pas une commande connue.");
        }
    }
}
