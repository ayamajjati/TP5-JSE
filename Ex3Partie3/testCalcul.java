package Ex3Partie3;

interface Calcul<T> {
    T addition(T a, T b);
}
class CalculEntier implements Calcul<Integer> {
    public Integer addition(Integer a, Integer b) {
        return a + b;
    }
}
class CalculDouble implements Calcul<Double> {
    public Double addition(Double a, Double b) {
        return a + b;
    }
}
class testCalcul {
    public static void main(String[] args) {
        CalculEntier ce = new CalculEntier();
        System.out.println("Addition entiers : " + ce.addition(5, 3));

        CalculDouble cd = new CalculDouble();
        System.out.println("Addition doubles : " + cd.addition(5.5, 3.2));
    }
}
