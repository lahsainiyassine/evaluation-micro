package ma.projet;

import ma.projet.beans.*;
import ma.projet.service.*;
import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GestionEtatCivilTest {
    @Test
    void testGestionEtatCivil() throws Exception {
        FemmeService femmeSrv = new FemmeService();
        HommeService hommeSrv = new HommeService();
        MariageService mariageSrv = new MariageService();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Créer 10 femmes
        Femme f1 = new Femme("Rami", "Salima", "0611", "Casa", sdf.parse("01/01/1970"));
        Femme f2 = new Femme("Ali", "Amal", "0612", "Casa", sdf.parse("01/02/1975"));
        Femme f3 = new Femme("Alaoui", "Wafa", "0613", "Rabat", sdf.parse("01/03/1980"));
        Femme f4 = new Femme("Alami", "Karima", "0614", "Fes", sdf.parse("01/04/1965"));
        Femme f5 = new Femme("Berrada", "Nadia", "0615", "Tanger", sdf.parse("01/05/1982"));
        Femme f6 = new Femme("Chraibi", "Sanae", "0616", "Agadir", sdf.parse("01/06/1985"));
        Femme f7 = new Femme("Idrissi", "Khadija", "0617", "Marrakech", sdf.parse("01/07/1987"));
        Femme f8 = new Femme("Tazi", "Houda", "0618", "Meknes", sdf.parse("01/08/1989"));
        Femme f9 = new Femme("Fassi", "Zineb", "0619", "Oujda", sdf.parse("01/09/1991"));
        Femme f10 = new Femme("Bennani", "Imane", "0620", "Kenitra", sdf.parse("01/10/1993"));
        for (Femme f : List.of(f1, f2, f3, f4, f5, f6, f7, f8, f9, f10)) femmeSrv.create(f);

        // Créer 5 hommes
        Homme h1 = new Homme("Safi", "Said", "0701", "Casa", sdf.parse("01/01/1965"));
        Homme h2 = new Homme("Benali", "Omar", "0702", "Rabat", sdf.parse("01/01/1970"));
        Homme h3 = new Homme("Kettani", "Rachid", "0703", "Fes", sdf.parse("01/01/1972"));
        Homme h4 = new Homme("Mansouri", "Karim", "0704", "Marrakech", sdf.parse("01/01/1975"));
        Homme h5 = new Homme("Sabri", "Hamid", "0705", "Tanger", sdf.parse("01/01/1978"));
        for (Homme h : List.of(h1, h2, h3, h4, h5)) hommeSrv.create(h);

        // Mariages de SAFI SAID (4 femmes au total : 3 en cours + 1 échoué)
        mariageSrv.create(new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f4));
        mariageSrv.create(new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f1));
        mariageSrv.create(new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f2));
        mariageSrv.create(new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f3));

        // Second mariage pour f4 (Karima) afin de tester femmes mariées >= 2 fois
        mariageSrv.create(new Mariage(sdf.parse("10/06/1992"), null, 1, h2, f4));

        // Vérifications
        assertEquals(10, femmeSrv.findAll().size());
        assertEquals("Alami", femmeSrv.findFemmeLaPlusAgee().getNom());
        assertEquals(4, hommeSrv.findEpousesEntreDates(h1.getId(), sdf.parse("01/01/1989"), sdf.parse("31/12/2001")).size());
        assertEquals(4, femmeSrv.nombreEnfantsEntreDates(f1.getId(), sdf.parse("01/01/1989"), sdf.parse("31/12/2001")));
        assertEquals(1, femmeSrv.findMarieesAuMoinsDeuxFois().size());
        assertEquals(1L, femmeSrv.countHommesMariesAQuatreFemmesEntreDates(sdf.parse("01/01/1989"), sdf.parse("31/12/2001")));
        hommeSrv.afficherMariagesHomme(h1.getId());
    }
}
