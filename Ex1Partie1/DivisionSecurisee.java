package Ex1Partie1;
import java.util.*;

public class DivisionSecurisee {
	static class CalculDivision {
		int a , b ;
		public CalculDivision(int a , int b){
			this.a=a;
			this.b=b;
		}
		public float division(int a , int b ) {
			if(b==0) {
				throw new  ArithmeticException("Division par zéro");
			}else return (float)a/b ;
		}
	}
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("enter le Numérateur : ");
			int a = sc.nextInt();
			System.out.println("enter le Dénominateur : ");
			int b = sc.nextInt();
			CalculDivision C = new CalculDivision(a,b);
			float res=C.division(a, b);
			System.out.println("Le resultat :"+res);
		}catch(ArithmeticException e1) {
			System.out.println("division par zéro");
		}catch(Exception e2) {
			System.out.println("Saisie invalide ");
		}
		sc.close();
	}
}
	