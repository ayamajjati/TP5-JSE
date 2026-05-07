package Ex8Partie3;

class Animal<T> {
    T nom;
    public Animal(T nom) { this.nom = nom; }
    public void afficher() { System.out.println("Animal : " + nom); }
}

class Chien extends Animal<String> {
    public Chien(String nom) { super(nom); }
}

public class TestAnimal {
    public static void main(String[] args) {
        Chien c = new Chien("Rex");
        c.afficher();
    }
}