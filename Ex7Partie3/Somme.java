package Ex7Partie3;

public class Somme {
	public static <T extends Number> double somme(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
    public static void main(String[] args) {
        System.out.println("Somme entiers : " + somme(5, 3));
        System.out.println("Somme doubles : " + somme(5.5, 3.2));
        System.out.println("Somme mixte : " + somme(5, 3.2));
    }
}
