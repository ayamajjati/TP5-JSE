package Ex9Partie2;

class PaiementRefuseException extends Exception {
    public PaiementRefuseException(String message) {
        super(message);
    }
}
class CarteExpireeException extends Exception {
    public CarteExpireeException(String message) {
        super(message);
    }
}

public class Paiement {
    static double plafond = 1000.0;
    static boolean carteExpiree = false;

    static void payer(double montant) throws PaiementRefuseException, CarteExpireeException {
        if (carteExpiree) {
            throw new CarteExpireeException("erreur : carte expirée !");
        }
        if (montant > plafond) {
            throw new PaiementRefuseException("erreur : montant dépasse le plafond !");
        }
        System.out.println("Paiement de " + montant + " effectué.");
    }

    public static void main(String[] args) {
        try {
            payer(1500);
        } catch (PaiementRefuseException e) {
            System.out.println(e.getMessage());
        } catch (CarteExpireeException e) {
            System.out.println(e.getMessage());
        }
        carteExpiree = true;
        try {
            payer(500);
        } catch (PaiementRefuseException e) {
            System.out.println(e.getMessage());
        } catch (CarteExpireeException e) {
            System.out.println(e.getMessage());
        }
    }
}