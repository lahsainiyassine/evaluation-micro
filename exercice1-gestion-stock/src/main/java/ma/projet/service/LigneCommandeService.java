package ma.projet.service;

import ma.projet.classes.LigneCommandeProduit;

public class LigneCommandeService extends AbstractHibernateDao<LigneCommandeProduit> {
    public LigneCommandeService() { super(LigneCommandeProduit.class); }
}
