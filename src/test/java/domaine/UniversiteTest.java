package domaine;

import exception.DegreeNotFoundException;
import exception.ForbidenNameException;
import exception.NameAlreadyExistsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UniversiteTest {

    private Universite universite;


    @BeforeEach
    void setUp() {
        universite = new Universite();
    }

    @Test
    void ajouter_un_diplome_dans_la_liste(){

        universite.ajouterDiplome("MIAGE",30,ETypeDiplome.MASTER);

        assertEquals("MIAGE", universite.getDiplomes().getFirst().getNom());
        assertEquals(30,universite.getDiplomes().getFirst().getMaxEtudiant());
        assertEquals(ETypeDiplome.MASTER,universite.getDiplomes().getFirst().getTypeDiplome());
    }

    @Test
    void impossible_d_ajouter_un_diplome_avec_un_nom_compris_dans_la_liste_des_mots_REPL(){

        assertThrows(ForbidenNameException.class,
        ()-> universite.ajouterDiplome("CREATE",30, ETypeDiplome.MASTER));
    }

    @Test
    void impossible_d_ajouter_un_diplome_avec_un_nom_qui_existe_deja(){
        universite.ajouterDiplome("MIAGE",30, ETypeDiplome.MASTER);

        assertThrows(NameAlreadyExistsException.class,
            ()-> universite.ajouterDiplome("MIAGE",30, ETypeDiplome.MASTER));
    }

    @Test
    void supprimer_un_diplome_de_la_liste(){
        universite.ajouterDiplome("MIAGE",30, ETypeDiplome.MASTER);
        assertEquals(1, universite.getDiplomes().size());

        universite.supprimerDiplome("MIAGE");
        assertEquals(0, universite.getDiplomes().size());
    }

    @Test
    void impossible_de_supprimer_un_diplome_qui_n_est_pas_dans_la_liste(){
        assertThrows(DegreeNotFoundException.class,
            ()-> universite.supprimerDiplome("MIAGE"));
    }

    @Test
    void modifier_un_diplome_de_la_liste(){
        universite.ajouterDiplome("MIAGE",30, ETypeDiplome.MASTER);
        universite.modifierDiplome("MIAGE","MIASHS",20);

        assertEquals("MIASHS", universite.getDiplomes().getFirst().getNom());
        assertEquals(20, universite.getDiplomes().getFirst().getMaxEtudiant());
    }

    @Test
    void impossible_de_modifier_un_diplome_qui_n_est_pas_dans_la_liste(){
        assertThrows(DegreeNotFoundException.class,
            ()-> universite.modifierDiplome("FAKE","MIASHS",20)
        );
    }

    @Test
    void impossible_de_mettre_un_max_etudiant_negatif_lors_de_la_modification(){
        universite.ajouterDiplome("MIAGE",30, ETypeDiplome.MASTER);

        assertThrows(IllegalArgumentException.class, ()->
            universite.modifierDiplome("MIAGE","MIASHS",-1)
        );
    }

    @Test
    void impossible_d_utiliser_un_mot_cle_lors_de_la_modification(){
        universite.ajouterDiplome("MIAGE",30, ETypeDiplome.MASTER);

        assertThrows(ForbidenNameException.class, ()->
                universite.modifierDiplome("MIAGE","CREATE",30)
        );
    }

    @Test
    void impossible_d_utiliser_un_diplome_existant_lors_de_la_modification(){
        universite.ajouterDiplome("MIAGE",30, ETypeDiplome.MASTER);
        universite.ajouterDiplome("STAPS",30, ETypeDiplome.MASTER);

        assertThrows(NameAlreadyExistsException.class, ()->
                universite.modifierDiplome("MIAGE","STAPS",30)
        );
    }

}