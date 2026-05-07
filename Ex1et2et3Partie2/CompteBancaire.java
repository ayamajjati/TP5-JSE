package Ex1et2et3Partie2;

class SoldeInsuffisantException extends Exception {
	public SoldeInsuffisantException(String message) {
        super(message);
    }
}
class MontantInvalideException extends Exception{
	public MontantInvalideException(String message) {
        super(message);
    }
}
public class CompteBancaire {
	String code;
	double solde;
	public CompteBancaire(String code, double solde) {
	    this.code = code;
	    this.solde = solde;
	}
	void retirer(double montant) throws SoldeInsuffisantException,MontantInvalideException{
		if (montant <= 0) {
	        throw new MontantInvalideException("erreur : montant invalide !");
	    }
		if (solde < montant) {
			throw new SoldeInsuffisantException("erreur : Solde insuffisant !");
		}
		solde -= montant;
        System.out.println("Retrait effectué. Solde : " + solde);
	}
	void verser(double montant) {
		solde += montant;
	    System.out.println("Versement effectué. Solde : " + solde);
	}
	public static void main(String[] args) {
		CompteBancaire compte = new CompteBancaire("C001", 1000);
		//compte.verser(500);
		try {
		    compte.retirer(2000);
		} catch (SoldeInsuffisantException e) {
		    System.out.println(e.getMessage());
		} catch (MontantInvalideException e) {
		    System.out.println(e.getMessage());
		}
		try {
		    compte.retirer(-100);
		} catch (SoldeInsuffisantException e) {
		    System.out.println(e.getMessage());
		} catch (MontantInvalideException e) {
		    System.out.println(e.getMessage());
		}
		
	}
}
