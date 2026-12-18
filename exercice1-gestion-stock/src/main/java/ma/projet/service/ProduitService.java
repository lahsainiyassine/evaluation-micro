package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProduitService extends AbstractHibernateDao<Produit> {
    public ProduitService() { super(Produit.class); }

    public List<Produit> findByCategorie(Categorie categorie) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT p FROM Produit p WHERE p.categorie.id = :cid", Produit.class)
                    .setParameter("cid", categorie.getId())
                    .list();
        }
    }

    public List<Produit> findProduitsCommandesEntreDeuxDates(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT DISTINCT l.produit FROM LigneCommandeProduit l WHERE l.commande.date BETWEEN :d1 AND :d2",
                    Produit.class)
                    .setParameter("d1", dateDebut)
                    .setParameter("d2", dateFin)
                    .list();
        }
    }

    public List<LigneCommandeProduit> findLignesByCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT l FROM LigneCommandeProduit l JOIN FETCH l.produit JOIN FETCH l.commande WHERE l.commande.id = :cid",
                    LigneCommandeProduit.class)
                    .setParameter("cid", commandeId)
                    .list();
        }
    }

    public void afficherProduitsCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Commande cmd = session.get(Commande.class, commandeId);
            if (cmd == null) return;
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
            System.out.println("Commande : " + cmd.getId() + "     Date : " + sdf.format(cmd.getDate()));
            System.out.println("Liste des produits :");
            System.out.printf("%-12s%-8s%s%n", "Référence", "Prix", "Quantité");
            List<LigneCommandeProduit> lignes = findLignesByCommande(commandeId);
            for (LigneCommandeProduit l : lignes) {
                System.out.printf("%-12s%.0f DH  %d%n", l.getProduit().getReference(), l.getProduit().getPrix(), l.getQuantite());
            }
        }
    }

    public List<Produit> findPrixSuperieur100() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Produit.findPrixSuperieur100", Produit.class).list();
        }
    }
}
