package Histoire_de_frais;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Etudiant{
    private int id;
    private String nom;
    private Date dateEntree;
    private List<Groupes> groupes;
    private List<Frais> frais;

}
