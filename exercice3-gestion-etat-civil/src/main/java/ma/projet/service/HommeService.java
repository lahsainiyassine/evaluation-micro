package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class HommeService extends AbstractHibernateDao<Homme> {
    public HommeService() { super(Homme.class); }

    public List<Femme> findEpousesEntreDates(int hommeId, Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT m.femme FROM Mariage m WHERE m.homme.id = :hid AND m.dateDebut BETWEEN :d1 AND :d2",
                    Femme.class)
                    .setParameter("hid", hommeId)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        }
    }

    public List<Mariage> findMariagesHomme(int hommeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT m FROM Mariage m JOIN FETCH m.femme JOIN FETCH m.homme WHERE m.homme.id = :hid ORDER BY m.dateDebut",
                    Mariage.class)
                    .setParameter("hid", hommeId)
                    .list();
        }
    }

    public void afficherMariagesHomme(int hommeId) {
        Homme h = findById(hommeId);
        if (h == null) return;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        List<Mariage> mariages = findMariagesHomme(hommeId);

        System.out.println("Nom : " + h.getNom().toUpperCase() + " " + h.getPrenom().toUpperCase());
        System.out.println("Mariages En Cours :");
        int idxEnCours = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() == null) {
                System.out.printf("%d. Femme : %s %s   Date Début : %s    Nbr Enfants : %d%n",
                        idxEnCours++, m.getFemme().getNom().toUpperCase(), m.getFemme().getPrenom().toUpperCase(),
                        sdf.format(m.getDateDebut()), m.getNbrEnfant());
            }
        }
        System.out.println("\nMariages échoués :");
        int idxEchoue = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() != null) {
                System.out.printf("%d. Femme : %s %s  Date Début : %s%nDate Fin : %s    Nbr Enfants : %d%n",
                        idxEchoue++, m.getFemme().getNom().toUpperCase(), m.getFemme().getPrenom().toUpperCase(),
                        sdf.format(m.getDateDebut()), sdf.format(m.getDateFin()), m.getNbrEnfant());
            }
        }
    }
}
