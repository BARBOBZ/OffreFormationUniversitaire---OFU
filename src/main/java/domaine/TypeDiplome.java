package domaine;

public enum TypeDiplome {
    BUT(3),
    LICENCE(3),
    MASTER(2),
    LICENCE_PRO(1);

    private int nbAnnee;

    private TypeDiplome(int nbAnnee) {
        this.nbAnnee = nbAnnee;
    }

    public int getNbAnnee() {
        return nbAnnee;
    }
}
