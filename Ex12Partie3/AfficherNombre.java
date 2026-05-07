package Ex12Partie3;
import java.util.List;

public class AfficherNombre {
    public static void afficherNombres(List<? extends Number> liste) {
        for (Number n : liste) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        afficherNombres(List.of(1, 2, 3));
        afficherNombres(List.of(1.1, 2.2, 3.3));
    }
}