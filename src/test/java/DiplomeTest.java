import domaine.Diplome;
import domaine.TypeDiplome;
import exception.ForbidenNameException;
import exception.NameAlreadyExistsException;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiplomeTest {

    @Test
    void creation_d_un_simple_diplome_fonctionne(){
        new Diplome(
                "MIAGE",
                new Date(2026, Calendar.JANUARY, 1),
                30,
                TypeDiplome.MASTER,
                6
        );
    }

    @Test
    void ajouter_un_diplome_dans_la_liste(){
        Diplome diplome = new Diplome(
                "MIAGE",
                new Date(2026, Calendar.JANUARY, 1),
                30,
                TypeDiplome.MASTER,
                6
        );


    }

    @Test
    void impossible_de_creer_un_diplome_avec_un_nom_compris_dans_la_liste_des_mots_reservees(){
        assertThrows(ForbidenNameException.class,
            ()->
                new Diplome(
                        "CREATE",
                        new Date(2026, Calendar.JANUARY, 1),
                        30,
                        TypeDiplome.MASTER,
                        6
                )
        );
    }

    @Test
    void impossible_d_ajouter_un_diplome_avec_un_nom_qui_existe_deja(){
        new Diplome(
            "MIAGE",
            new Date(2026, Calendar.JANUARY, 1),
            30,
            TypeDiplome.MASTER,
            6
        );

        assertThrows(NameAlreadyExistsException.class,
            ()-> new Diplome(
                    "MIAGE",
                    new Date(2026, Calendar.JANUARY, 1),
                    30,
                    TypeDiplome.MASTER,
                    6
            ));
    }

    @Test
    void NOMINAL_ajouter_un_diplome(){

        Diplome diplome = new Diplome();

    }
}