package ma.projet;

import ma.projet.classes.*;
import ma.projet.service.*;
import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GestionStockTest {
    @Test
    void testGestionStock() throws Exception {
        CategorieService catSrv = new CategorieService();
        ProduitService prodSrv = new ProduitService();
        CommandeService cmdSrv = new CommandeService();
        LigneCommandeService lcpSrv = new LigneCommandeService();

        Categorie c1 = new Categorie("INFO", "Informatique");
        Categorie c2 = new Categorie("PERI", "Périphériques");
        catSrv.create(c1);
        catSrv.create(c2);

        Produit p1 = new Produit("ES12", 120f, c1);
        Produit p2 = new Produit("ZR85", 100f, c1);
        Produit p3 = new Produit("EE85", 200f, c2);
        prodSrv.create(p1);
        prodSrv.create(p2);
        prodSrv.create(p3);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Commande cmd = new Commande(sdf.parse("14/03/2013"));
        cmdSrv.create(cmd);

        lcpSrv.create(new LigneCommandeProduit(7, p1, cmd));
        lcpSrv.create(new LigneCommandeProduit(14, p2, cmd));
        lcpSrv.create(new LigneCommandeProduit(5, p3, cmd));

        assertEquals(2, prodSrv.findByCategorie(c1).size());
        assertEquals(3, prodSrv.findProduitsCommandesEntreDeuxDates(sdf.parse("01/03/2013"), sdf.parse("31/03/2013")).size());
        assertEquals(2, prodSrv.findPrixSuperieur100().size());
        prodSrv.afficherProduitsCommande(cmd.getId());
        List<LigneCommandeProduit> lignes = prodSrv.findLignesByCommande(cmd.getId());
        assertEquals(3, lignes.size());
    }
}
