package domaine;

public class Diplome {

    private String nom;
    private int maxEtudiant;
    private ETypeDiplome typeDiplome;
    private static final int MAX_UE = 6;

    public Diplome(String nom, int maxEtudiant, ETypeDiplome typeDiplome){
        if(maxEtudiant < 0){
            throw new IllegalArgumentException("Le nombre max d'étudiant ne peut pas être négatif, reçu : "+ maxEtudiant);
        }
        if(nom.isBlank()){
            throw new IllegalArgumentException("Le nom de diplômme ne peut pas être vide.");
        }
        this.nom=nom;
        this.maxEtudiant=maxEtudiant;
        this.typeDiplome=typeDiplome;
    }

    public String getNom() {
        return nom;
    }

    public  int getMaxEtudiant() {
        return maxEtudiant;
    }


    public ETypeDiplome getTypeDiplome() {
        return typeDiplome;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setMaxEtudiant(int maxEtudiant) {
        this.maxEtudiant = maxEtudiant;
    }

}
