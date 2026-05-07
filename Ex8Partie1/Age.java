package Ex8Partie1;

public class Age {
	static void verifierAge(int age) throws Exception{
		if (age < 18) {
	        throw new Exception("erreur : age < 18");
	    }
	    System.out.println("age valide : " + age);
	}
	public static void main(String[] args) {
		try {
			verifierAge(20);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
