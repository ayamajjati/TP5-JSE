package Ex9Partie3;

class Vehicule<T> {
    T vitesse;
    public Vehicule(T vitesse) { this.vitesse = vitesse; }
    public void afficher() { System.out.println("Vitesse : " + vitesse); }
}
class Voiture<T> extends Vehicule<T> {
    public Voiture(T vitesse) { super(vitesse); }
}
public class TestVehicule {
    public static void main(String[] args) {
        Voiture<Integer> v1 = new Voiture<>(120);
        v1.afficher();
        Voiture<Double> v2 = new Voiture<>(180.5);
        v2.afficher();
    }
}
