package Ex6Partie2;

class StockInsuffisantException extends Exception{
	public StockInsuffisantException(String message) {
		super(message);
	}
}

public class Produit {
	int stock;
	String nom;
	public Produit(String nom,int stock) {
		this.nom=nom;
		this.stock=stock;
	}
	void retirerDuStock(int quantite) throws StockInsuffisantException {
		if(quantite > stock) {
			throw new StockInsuffisantException("erreur : stock insuffisant");
		}
		stock -=quantite;
		System.out.println("retrait effectué avec succées ");
	}
	public static void main(String[] args) {
		Produit p = new Produit("creme",5);
		try {
			p.retirerDuStock(10);
		}catch(StockInsuffisantException e) {
			System.out.println(e.getMessage());
		}
	}
}
