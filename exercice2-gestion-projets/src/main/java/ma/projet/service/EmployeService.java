package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class EmployeService extends AbstractHibernateDao<Employe> {
    public EmployeService() { super(Employe.class); }

    public List<EmployeTache> findTachesRealiseesParEmploye(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT et FROM EmployeTache et JOIN FETCH et.tache WHERE et.employe.id = :eid",
                    EmployeTache.class)
                    .setParameter("eid", employeId)
                    .list();
        }
    }

    public List<Projet> findProjetsGeresParEmploye(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT p FROM Projet p WHERE p.chefProjet.id = :eid",
                    Projet.class)
                    .setParameter("eid", employeId)
                    .list();
        }
    }
}
