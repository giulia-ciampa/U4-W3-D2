package giuliaciampa.DAO;

import giuliaciampa.entities.Evento;
import giuliaciampa.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventsDAO {

    //ATTRIBUTO
    private final EntityManager entityManager;

    //COSTRUTTORE
    public EventsDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Evento nuovoEvento) {
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.persist(nuovoEvento);
        transaction.commit();
        System.out.println("l'evento " + nuovoEvento + " è stato aggiunto con successo");
    }

    public Evento findById(long id) {
        Evento fromDB = this.entityManager.find(Evento.class, id);
        if (fromDB == null) {
            throw new NotFoundException(id + "non trovato");
        }
        return fromDB;
    }

    public void findByIdAndRemove(long id) {
        Evento fromDB = this.findById(id);
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.remove(fromDB);
        transaction.commit();
    }
}
