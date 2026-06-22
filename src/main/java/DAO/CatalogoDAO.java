package DAO;
import Save.entities.Catalogo;
import Save.entities.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class CatalogoDAO {
    private EntityManager em;
    public CatalogoDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Catalogo elemento) {
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(elemento);
            transaction.commit();
            System.out.println("Elemento salvato: " + elemento.getIsbn());
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Errore" + e.getMessage());
        }
    }

    public Catalogo findByIsbn(String isbn) {
        Catalogo elemento = em.find(Catalogo.class, isbn);
        return elemento;
    }

    public void deleteByIsbn(String isbn) {
        Catalogo elementoTrovato = em.find(Catalogo.class, isbn);

        if (elementoTrovato != null) {
            EntityTransaction transaction = em.getTransaction();
            try {
                transaction.begin();
                em.remove(elementoTrovato);
                transaction.commit();
                System.out.println("Elemento: " + isbn + " eliminato");
            } catch (Exception e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                System.err.println("Errore: " + e.getMessage());
            }
        } else {
            System.out.println("Impossibile eliminare: " + isbn);
        }
    }

    public List<Libro> findByAutore(String autore) {
        try {
            TypedQuery<Libro> query = em.createQuery("SELECT l FROM Libro l WHERE l.autore = :autore", Libro.class);
            query.setParameter("autore", autore);
            return query.getResultList();
        } catch (Exception e) {
            System.err.println("Errore" + e.getMessage());
            return java.util.Collections.emptyList();
        }
    }
}