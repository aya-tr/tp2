package tp2;

public class TestBanque {
    public static void main(String[] args) {

        Banque b = new Banque("MarocBank", 1500);

        CompteBancaire c1 = new CompteBancaire("Aya", 1000, 500);
        CompteBancaire c2 = new CompteBancaire("Sara", 2000, 300);
        CompteBancaire c3 = new CompteBancaire("Ali", 500, 200);

        b.ajouterCompte(c1);
        b.ajouterCompte(c2);
        b.ajouterCompte(c3);

        // opérations
        c1.deposer(500);
        c1.retirer(200);

        c2.virementVers(c3, 300);

        // afficher
        b.afficherTous();

        // intérêts
        c2.calculerSoldeAvecInterets();
        c2.calculerSoldeAvecInterets(0.015);

        // infos globales
        System.out.println("Nombre total de comptes: " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'intérêt: " + CompteBancaire.getTauxInteretAnnuel());

        // intérêts
        System.out.println("C1 avec intérêts: " + c1.calculerSoldeAvecInterets());
        System.out.println("C2 avec intérêts: " + c2.calculerSoldeAvecInterets(0.015));

        // nombre de comptes
        System.out.println("Nombre total de comptes: " + CompteBancaire.getNbComptes());
        System.out.println("taux d'intéret annuel: " + CompteBancaire.getTauxInteretAnnuel());

    }
}

