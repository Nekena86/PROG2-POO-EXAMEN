import Histoire_de_frais.Etudiant;
import Histoire_de_frais.Frais;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;

public class StatusFrais {
   private Etudiant etudiant1;
   private Etudiant etudiant2;
   private Instant deadline;
   private Frais frais1;
   private Frais frais2;



    @BeforeEach
    void setUP(){
        var frais = new Frais();

        etutiant1 = new Etudiant();
        etudiant1 = new Etudiant();

    }

    @Test
    void testStatusFrais(){
         etudiant1.setFrais(new ArrayList<>());
         etudiant1.getFrais().add(frais1);
         etudiant1.getFrais().add(frais2);

         assert (etudiant1.getFrais().get(0).getStatusFrais() == Frais.status.EN_COURS);
         assert (etudiant1.getFrais().get(1).getStatusFrais() == Frais.status.EN_COURS);
    }
}


