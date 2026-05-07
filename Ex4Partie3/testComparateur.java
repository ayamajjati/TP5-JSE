package Ex4Partie3;

interface Comparateur<T> {
    int comparer(T a, T b);
}
class ComparateurEntier implements Comparateur<Integer> {
    public int comparer(Integer a, Integer b) {
        return a - b;
    }
}
class ComparateurString implements Comparateur<String> {
    public int comparer(String a, String b) {
        return a.length() - b.length();
    }
}
public class testComparateur {
    public static void main(String[] args) {
        ComparateurEntier ce = new ComparateurEntier();
        System.out.println("Comparaison entiers : " + ce.comparer(5, 3));

        ComparateurString cs = new ComparateurString();
        System.out.println("Comparaison strings : " + cs.comparer("Bonjour", "Hi"));
    }
}