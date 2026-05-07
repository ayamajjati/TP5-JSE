package Ex7Partie1;

public class Propagation {
	static void C() {
		throw new RuntimeException("erreur lancée dans C");
	}
	static void B() {
		C();
	}
	static void A() {
		try {
            B();
        } catch (Exception e) {
            System.out.println("A a géré l'exception : " + e.getMessage());
        }
	}
	public static void main(String[] args) {
		A();
	}
}
