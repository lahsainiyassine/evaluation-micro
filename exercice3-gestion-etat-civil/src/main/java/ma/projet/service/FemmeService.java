package ma.projet.service;

import jakarta.persistence.criteria.*;
import ma.projet.beans.Femme;
import ma.projet.beans.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class FemmeService extends AbstractHibernateDao<Femme> {
    public FemmeService() { super(Femme.class); }

    public int nombreEnfantsEntreDates(int femmeId, Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Object res = session.createNamedQuery("Femme.nombreEnfantsEntreDates")
                    .setParameter("fid", femmeId)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .getSingleResult();
            return res == null ? 0 : ((Number) res).intValue();
        }
    }

    public List<Femme> findMarieesAuMoinsDeuxFois() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Femme.marieesAuMoinsDeuxFois", Femme.class).list();
        }
    }

    public Femme findFemmeLaPlusAgee() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Femme> list = session.createQuery("SELECT f FROM Femme f ORDER BY f.dateNaissance ASC", Femme.class)
                    .setMaxResults(1)
                    .list();
            return list.isEmpty() ? null : list.get(0);
        }
    }

    public long countHommesMariesAQuatreFemmesEntreDates(Date d1, Date d2) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Integer> cq = cb.createQuery(Integer.class);
            Root<Mariage> root = cq.from(Mariage.class);
            cq.select(root.get("homme").get("id"))
              .where(cb.between(root.get("dateDebut"), d1, d2))
              .groupBy(root.get("homme").get("id"))
              .having(cb.equal(cb.countDistinct(root.get("femme").get("id")), 4L));
            return session.createQuery(cq).list().size();
        }
    }
}
