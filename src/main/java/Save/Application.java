package Save;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import DAO.CatalogoDAO;
import DAO.UtenteDAO;
import DAO.PrestitoDAO;
import Save.entities.Libro;
import Save.entities.Rivista;
import Save.entities.Periodicita;
import Save.entities.Utente;
import java.time.LocalDate;

public class Application {
    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u4-w3-d5pu");
    public static void main(String[] args) {
        EntityManager em = entityManagerFactory.createEntityManager();

        CatalogoDAO catalogoDAO = new CatalogoDAO(em);
        UtenteDAO utenteDAO = new UtenteDAO(em);
        PrestitoDAO prestitoDAO = new PrestitoDAO(em);

        try {
            System.out.println("Inserimento in catalogo");

            Libro libro1 = new Libro("362-2313-12", "Prova", 2026, 200, "Save", "Horror");
            Rivista rivista1 = new Rivista("1111-111-9", "Cucina", 2026, 30, Periodicita.MENSILE);

            catalogoDAO.save(libro1);
            catalogoDAO.save(rivista1);
            System.out.println("Inserimenti completati");

            System.out.println("provo la ricerca");

            String autoreDaCercare = "Save";
            System.out.println("Cerco i libri di: " + autoreDaCercare);

            java.util.List<Libro> libriTrovati = catalogoDAO.findByAutore(autoreDaCercare);

            for (Libro libro : libriTrovati) {
                System.out.println("Trovato: " + libro.getTitolo() + " con Isbn: " +  libro.getIsbn());
            }
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        } finally {
            em.close();
            entityManagerFactory.close();
        }
    }
}