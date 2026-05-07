package Ex2Partie3;

public class Paire<T, U> {
    T premier;
    U second;

    public Paire(T premier, U second) {
        this.premier = premier;
        this.second = second;
    }

    public void afficherPaire() {
        System.out.println("(" + premier + ", " + second + ")");
    }

    public static void main(String[] args) {
        Paire<String, Integer> p1 = new Paire<>("Aya", 20);
        p1.afficherPaire();

        Paire<String, String> p2 = new Paire<>("Nom", "Aya");
        p2.afficherPaire();
    }
}