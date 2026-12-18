package ma.projet.service;

import ma.projet.classes.Commande;

public class CommandeService extends AbstractHibernateDao<Commande> {
    public CommandeService() { super(Commande.class); }
}
