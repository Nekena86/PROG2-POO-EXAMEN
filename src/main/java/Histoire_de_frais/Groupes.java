package Histoire_de_frais;

import java.util.List;

public class Groupes {
    private final int id;
    private final String nom;
    private final List<Etudiant> etudiants;

    public Groupes (int id, String nom, List<Etudiant> etudiants){
        this.id = id;
        this.nom = nom;
        this.etudiants = etudiants;
    }

}
