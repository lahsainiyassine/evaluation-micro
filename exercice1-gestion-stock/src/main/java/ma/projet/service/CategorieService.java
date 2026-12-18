package ma.projet.service;

import ma.projet.classes.Categorie;

public class CategorieService extends AbstractHibernateDao<Categorie> {
    public CategorieService() { super(Categorie.class); }
}
