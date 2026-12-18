package ma.projet.service;

import ma.projet.classes.EmployeTache;

public class EmployeTacheService extends AbstractHibernateDao<EmployeTache> {
    public EmployeTacheService() { super(EmployeTache.class); }
}
