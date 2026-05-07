package Ex11Partie3;
import java.util.List;
public class AfficherListe {
    public static void afficherListe(List<?> liste) {
        for (Object element : liste) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        afficherListe(List.of(1, 2, 3));
        afficherListe(List.of("Bonjour", "Aya"));
    }
}