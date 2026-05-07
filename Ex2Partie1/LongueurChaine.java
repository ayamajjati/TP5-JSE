package Ex2Partie1;

import java.util.Scanner;

public class LongueurChaine {
	static class Chaine{
		String chaine;
		public Chaine(String chaine) {
			this.chaine=chaine;
		}
		public void CalculLongueur(String chaine) {
			System.out.println("La longueur de la chaine :"+chaine.length());
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("entrer une chaine : ");
		String chaine = sc.next();
		Chaine c = new Chaine(chaine);
		if(chaine != null) {
			c.CalculLongueur(chaine);
		}else {
			System.out.println("La chaine est null");
		}
		String chaineNull = null;
		try {
			c.CalculLongueur(chaineNull);
		}catch(NullPointerException e) {
			System.out.println("erreur : chaine null");
		}
		sc.close();
	}
}
