package Ex5Partie2;

class  AuthentificationException extends Exception{
	public AuthentificationException(String message) {
		super(message);
	}
}

public class Authentification {
	static void login(String username, String password) throws AuthentificationException{
		if(!username.equals("admin") || !password.equals("1234")) {
			throw new AuthentificationException("identifiants incorrects");
		}
		System.out.println("Connexion réussie ");
	}
	public static void main(String[] args) {
        try {
            login("user", "0000");
        } catch (AuthentificationException e) {
            System.out.println(e.getMessage());
        }
        try {
            login("admin", "1234");
        } catch (AuthentificationException e) {
            System.out.println(e.getMessage());
        }
    }
}
