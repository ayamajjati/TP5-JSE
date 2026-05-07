package EX1Partie3;

public class Boite<T> {
	T contenu;
    public void setContenu(T contenu) {
        this.contenu = contenu;
    }
    public T getContenu() {
        return contenu;
    }
    public static void main(String[] args) {
        Boite<String> boiteString = new Boite<>();
        boiteString.setContenu("Bonjour");
        System.out.println("Contenu : " + boiteString.getContenu());

        Boite<Integer> boiteInt = new Boite<>();
        boiteInt.setContenu(42);
        System.out.println("Contenu : " + boiteInt.getContenu());
    }
}
