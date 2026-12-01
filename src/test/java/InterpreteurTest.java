import domaine.Universite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpreteurTest {

    private Universite universite;
    private Interpreteur interpreteur;

    @BeforeEach
    void setUp() {
        universite = new Universite();
        interpreteur = new Interpreteur(universite);
    }

    @Test
    void commande_hors_ECommandeREPL_est_refuse(){
        String resultat = interpreteur.executer("BLABLA");

        assertEquals("ERREUR : BLABLA n'est pas une commande connue.", resultat);
    }

    @Test
    void executer_ajouter_fonctionne_pour_un_diplome(){
        String resultat = interpreteur.executer("CREATE DEGREE MIAGE Master 30");

        assertEquals("OK : diplôme MIAGE créé", resultat);
        assertEquals("MIAGE", universite.getDiplomes().getFirst().getNom());
    }

    @Test
    void executer_modifier_fonctionne_pour_un_diplome(){
        interpreteur.executer("CREATE DEGREE MIASHS Master 30");

        String resultat = interpreteur.executer("EDIT DEGREE MIASHS MIAGE 60");

        assertEquals("OK : diplôme MIAGE modifié correctement.", resultat);
        assertEquals("MIAGE", universite.getDiplomes().getFirst().getNom());
    }
}