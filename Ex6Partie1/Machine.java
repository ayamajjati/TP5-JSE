package Ex6Partie1;

public class Machine {
	boolean etat;
	public Machine() {
        this.etat = false;
	}
	public void demarrer() {
        if (etat == true) {
            throw new IllegalStateException("erreur : la machine est déjà ON");
        }
        etat = true;
        System.out.println("Machine démarrée avec succès !");
    }
	public static void main(String[] args) {
        Machine m = new Machine();

        try {
            m.demarrer(); 
            m.demarrer(); 
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}

