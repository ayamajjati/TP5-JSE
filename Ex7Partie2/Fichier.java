package Ex7Partie2;

class  QuotaDepasseException extends Exception{
	public  QuotaDepasseException(String message) {
		super(message);
	}
}

public class Fichier {
	static double limite = 100.0;
	static void telechargerFichier(double taille) throws QuotaDepasseException {
        if (taille > limite) {
            throw new QuotaDepasseException("erreur : quota dépassé !");
        }
        System.out.println("Téléchargement de " + taille + "Mo effectué.");
    }
	public static void main(String[] args) {
        try {
            telechargerFichier(150);
        } catch (QuotaDepasseException e) {
            System.out.println(e.getMessage());
        }
    }
}
