package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class ProjetService extends AbstractHibernateDao<Projet> {
    public ProjetService() { super(Projet.class); }

    public List<Tache> findTachesPlanifiees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT t FROM Tache t WHERE t.projet.id = :pid", Tache.class)
                    .setParameter("pid", projetId)
                    .list();
        }
    }

    public List<EmployeTache> findTachesRealiseesAvecDates(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT et FROM EmployeTache et JOIN FETCH et.tache WHERE et.tache.projet.id = :pid",
                    EmployeTache.class)
                    .setParameter("pid", projetId)
                    .list();
        }
    }

    public void afficherTachesRealisees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Projet projet = session.get(Projet.class, projetId);
            if (projet == null) return;
            SimpleDateFormat headerFmt = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
            SimpleDateFormat rowFmt = new SimpleDateFormat("dd/MM/yyyy");
            System.out.println("Projet : " + projet.getId() + "      Nom : " + projet.getNom()
                    + "     Date début : " + headerFmt.format(projet.getDateDebut()));
            System.out.println("Liste des tâches:");
            System.out.printf("%-4s%-15s%-20s%s%n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");
            for (EmployeTache et : findTachesRealiseesAvecDates(projetId)) {
                System.out.printf("%-4d%-15s%-20s%s%n",
                        et.getTache().getId(),
                        et.getTache().getNom(),
                        rowFmt.format(et.getDateDebutReelle()),
                        rowFmt.format(et.getDateFinReelle()));
            }
        }
    }
}
