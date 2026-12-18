package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class TacheService extends AbstractHibernateDao<Tache> {
    public TacheService() { super(Tache.class); }

    public List<Tache> findPrixSuperieur1000() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Tache.findPrixSuperieur1000", Tache.class).list();
        }
    }

    public List<EmployeTache> findRealiseesEntreDeuxDates(Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT et FROM EmployeTache et JOIN FETCH et.tache WHERE et.dateDebutReelle >= :d1 AND et.dateFinReelle <= :d2",
                    EmployeTache.class)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        }
    }
}
