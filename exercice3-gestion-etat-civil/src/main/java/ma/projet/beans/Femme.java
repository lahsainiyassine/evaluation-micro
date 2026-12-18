package ma.projet.beans;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@NamedQuery(
        name = "Femme.marieesAuMoinsDeuxFois",
        query = "SELECT m.femme FROM Mariage m GROUP BY m.femme HAVING COUNT(m) >= 2"
)
@NamedNativeQuery(
        name = "Femme.nombreEnfantsEntreDates",
        query = "SELECT COALESCE(SUM(m.nbrEnfant), 0) FROM Mariage m WHERE m.femme_id = :fid AND m.dateDebut BETWEEN :d1 AND :d2"
)
public class Femme extends Personne {
    @OneToMany(mappedBy = "femme")
    private List<Mariage> mariages = new ArrayList<>();

    public Femme() {}

    public Femme(String nom, String prenom, String telephone, String adresse, Date dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() { return mariages; }
    public void setMariages(List<Mariage> mariages) { this.mariages = mariages; }
}
