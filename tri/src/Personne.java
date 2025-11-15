public class Personne {
    private int id;
    private String nom;
    private String numero;
    private int age;

    public Personne(int id, String nom, String numero, int age) {
        this.id = id;
        this.nom = nom;
        this.numero = numero;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    // alternate name in case other code expects getName
    public String getName() {
        return nom;
    }

    public String getNumero() {
        return numero;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Personne{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", numero='" + numero + '\'' +
                ", age=" + age +
                '}';
    }
}