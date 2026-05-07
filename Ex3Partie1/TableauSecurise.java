package Ex3Partie1;

import java.util.*;

public class TableauSecurise {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int[] tableau = {10, 20, 30, 40, 50};
        System.out.println("entrer un index :");
        int index = sc.nextInt();
        if (index >= 0 && index < tableau.length) {
            System.out.println("tableau[" + index + "] = " + tableau[index]);
        } else {
            System.out.println("index hors limites");
        }
        try {
            System.out.println("tableau[" + index + "] = " + tableau[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("erreur : index hors limites");
        }
        sc.close();
	}
}
