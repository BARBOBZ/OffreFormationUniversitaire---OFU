package domaine;

public enum ETypeDiplome {
    BUT(3),
    LICENCE(3),
    MASTER(2),
    LICENCE_PRO(1);

    private int nbAnnee;

    private ETypeDiplome(int nbAnnee) {
        this.nbAnnee = nbAnnee;
    }

    public int getNbAnnee() {
        return nbAnnee;
    }
}
