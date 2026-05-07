package Ex6Partie3;

public class Tableau {
    public static <T> void afficherTableau(T[] tableau) {
        for (T element : tableau) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    public static <T> T getPremier(T[] tableau) {
        return tableau[0];
    }
    public static void main(String[] args) {
        Integer[] entiers = {1, 2, 3, 4, 5};
        String[] mots = {"Bonjour", "Ingénieur ", "Aya"};

        afficherTableau(entiers);
        afficherTableau(mots);

        System.out.println("Premier entier : " + getPremier(entiers));
        System.out.println("Premier mot : " + getPremier(mots));
    }
}