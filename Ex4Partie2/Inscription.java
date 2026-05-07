package Ex4Partie2;

class EmailInvalideException extends Exception{
	public EmailInvalideException(String message) {
		super(message);
	}
}
class AgeInvalideException extends Exception{
	public AgeInvalideException(String message) {
		super(message);
	}
}

public class Inscription {
	static void inscrire(String email, int age) throws EmailInvalideException, AgeInvalideException{
		if(!email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
			throw new EmailInvalideException("erreur : email invalide ");
		}
		if(age<18) {
			throw new AgeInvalideException("erreur : age invalide");
		}
		System.out.println("Inscription réussie : " + email + ", age : " + age);
	}
	
	public static void main(String[] args) {
		try {
            inscrire("aya123@gmail.com", 17);
        } catch (EmailInvalideException e) {
            System.out.println(e.getMessage());
        } catch (AgeInvalideException e) {
            System.out.println(e.getMessage());
        }
		try {
            inscrire("aya123", 20);
        } catch (EmailInvalideException e) {
            System.out.println(e.getMessage());
        } catch (AgeInvalideException e) {
            System.out.println(e.getMessage());
        }
	}
}
