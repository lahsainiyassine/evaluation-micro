package ma.projet;

import ma.projet.classes.*;
import ma.projet.service.*;
import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;

import static org.junit.jupiter.api.Assertions.*;

class GestionProjetsTest {
    @Test
    void testGestionProjets() throws Exception {
        EmployeService empSrv = new EmployeService();
        ProjetService projSrv = new ProjetService();
        TacheService tacheSrv = new TacheService();
        EmployeTacheService etSrv = new EmployeTacheService();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Employe e1 = new Employe("Lahsaini", "Yassine", "0600000001");
        empSrv.create(e1);

        Projet p = new Projet("Gestion de stock", sdf.parse("14/01/2013"), sdf.parse("30/05/2013"), e1);
        projSrv.create(p);

        Tache t1 = new Tache("Analyse", sdf.parse("01/02/2013"), sdf.parse("28/02/2013"), 1500, p);
        Tache t2 = new Tache("Conception", sdf.parse("01/03/2013"), sdf.parse("20/03/2013"), 2000, p);
        Tache t3 = new Tache("Développement", sdf.parse("01/04/2013"), sdf.parse("30/04/2013"), 900, p);
        tacheSrv.create(t1);
        tacheSrv.create(t2);
        tacheSrv.create(t3);

        etSrv.create(new EmployeTache(sdf.parse("10/02/2013"), sdf.parse("20/02/2013"), e1, t1));
        etSrv.create(new EmployeTache(sdf.parse("10/03/2013"), sdf.parse("15/03/2013"), e1, t2));
        etSrv.create(new EmployeTache(sdf.parse("10/04/2013"), sdf.parse("25/04/2013"), e1, t3));

        assertEquals(3, empSrv.findTachesRealiseesParEmploye(e1.getId()).size());
        assertEquals(1, empSrv.findProjetsGeresParEmploye(e1.getId()).size());
        assertEquals(3, projSrv.findTachesPlanifiees(p.getId()).size());
        assertEquals(2, tacheSrv.findPrixSuperieur1000().size());
        assertEquals(2, tacheSrv.findRealiseesEntreDeuxDates(sdf.parse("01/02/2013"), sdf.parse("31/03/2013")).size());
        projSrv.afficherTachesRealisees(p.getId());
    }
}
