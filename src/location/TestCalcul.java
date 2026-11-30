package location;

// Petit programme de test (console) pour verifier les calculs
// avec l'exemple de l'enonce : Peugeot 208, 100 DT/jour, 6 jours, assurance + GPS
// Resultat attendu : base 600, services 180, total 780, reduction 5% = 39, a payer 741
public class TestCalcul {

    public static void main(String[] args) {
        Voiture v = new Voiture("123TU4567", "Peugeot 208", "Classique", 5, 100);
        Client c = new Client("Ben Ali", "Ahmed", "22123456");

        // assurance = true, gps = true, conducteur = false, siegeBebe = false
        Reservation r = new Reservation(1, c, v, 6, true, true, false, false);

        System.out.println("Montant de base   : " + r.calculerMontantBase() + " DT");
        System.out.println("Cout des services : " + r.calculerCoutServices() + " DT");
        System.out.println("Total             : " + r.calculerTotal() + " DT");
        System.out.println("Reduction         : " + r.getPourcentageReduction() + " %");
        System.out.println("Montant reduction : " + r.calculerMontantReduction() + " DT");
        System.out.println("Montant a payer   : " + r.calculerMontantAPayer() + " DT");
    }
}
