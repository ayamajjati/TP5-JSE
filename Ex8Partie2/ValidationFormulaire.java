package Ex8Partie2;

class ChampObligatoireException extends Exception {
    public ChampObligatoireException(String message) {
        super(message);
    }
}
public class ValidationFormulaire {

    static void validerFormulaire(String nom, String email) throws ChampObligatoireException {
        if (nom == null || nom.isEmpty()) {
            throw new ChampObligatoireException("erreur : le champ nom est obligatoire !");
        }
        if (email == null || email.isEmpty()) {
            throw new ChampObligatoireException("erreur : le champ email est obligatoire !");
        }
        System.out.println("Formulaire valide : " + nom + " et " + email);
    }

    public static void main(String[] args) {
        try {
            validerFormulaire("", "aya@gmail.com");
        } catch (ChampObligatoireException e) {
            System.out.println(e.getMessage());
        }
        try {
            validerFormulaire("Aya", "");
        } catch (ChampObligatoireException e) {
            System.out.println(e.getMessage());
        }
    }
}