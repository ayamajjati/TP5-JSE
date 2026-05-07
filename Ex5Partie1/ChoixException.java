package Ex5Partie1;

import java.util.*;

public class ChoixException {
	static int racineCarree(int x) {
		if(x<0) {
			throw new IllegalArgumentException("erreur : x est negatif");
		}
		return (int) Math.sqrt(x);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("entrer un nombre :");
		int x = sc.nextInt();
		try {
			System.out.println("Racine carrée est :"+racineCarree(x));
		}catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}catch (Exception e) {
		    System.out.println("erreur inattendue : " + e.getMessage());
		}
		sc.close();
	}
}
