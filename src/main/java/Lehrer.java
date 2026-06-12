import jakarta.persistence.*;

@Entity
public class Lehrer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nachname;
    private String vorname;

    public Lehrer() {}

    // Getter & Setter
    public int getId() { return id; }
    public String getNachname() { return nachname; }
    public void setNachname(String nachname) { this.nachname = nachname; }
    public String getVorname() { return vorname; }
    public void setVorname(String vorname) { this.vorname = vorname; }

    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("SchuleJPA");
        System.out.println("Verbindung erfolgreich!");
        EntityManager em = emf.createEntityManager();

        //neuen Lehrer einfügen
        Lehrer lehrer = new Lehrer();
        lehrer.setVorname("Hans-Peter");
        lehrer.setNachname("Wurst");

        //In db speichern
        em.getTransaction().begin();
        em.persist(lehrer);
        em.getTransaction().commit();
        System.out.println("Lehrer gespeichert mit ID: " + lehrer.getId());

        em.close();
        emf.close();
    }
}