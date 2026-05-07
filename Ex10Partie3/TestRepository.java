package Ex10Partie3;
class User {
    String nom;
    public User(String nom) { this.nom = nom; }
    public String toString() { return "User : " + nom; }
}
class Repository<T> {
    void save(T obj) {
        System.out.println("Sauvegarde : " + obj);
    }
}
class UserRepository extends Repository<User> { }
public class TestRepository {
    public static void main(String[] args) {
        UserRepository ur = new UserRepository();
        ur.save(new User("Aya"));
    }
}