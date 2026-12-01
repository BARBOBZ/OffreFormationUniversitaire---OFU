package domaine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiplomeTest {

    @Test
    void un_diplome_ne_peut_pas_avoir_un_nombre_d_eleve_negatif(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Diplome("MIAGE",-1,ETypeDiplome.MASTER);
        });
    }

    @Test
    void un_nom_de_diplome_ne_peut_pas_etre_vide(){
        assertThrows(IllegalArgumentException.class, () -> {
            new Diplome("   ",30,ETypeDiplome.MASTER);
        });
    }
}