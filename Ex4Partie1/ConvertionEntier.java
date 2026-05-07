package Ex4Partie1;

import java.util.*;

public class ConvertionEntier {
	static int convertir(String chaine) {
	    return Integer.parseInt(chaine);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    System.out.println("entrer une chaine : ");
	    String chaine = sc.next();
	    try {
	        int resultat = convertir(chaine);
	        System.out.println("Conversion : " + resultat);
	    } catch (NumberFormatException e) {
	        System.out.println("erreur de conversion !");
	    }
	    sc.close();
	}
}
