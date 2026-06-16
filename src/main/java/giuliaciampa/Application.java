package giuliaciampa;

import giuliaciampa.DAO.EventsDAO;
import giuliaciampa.entities.Evento;
import giuliaciampa.entities.TipoEvento;
import giuliaciampa.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("gestioneeventi");

    public static void main(String[] args) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EventsDAO eventsDAO = new EventsDAO(entityManager);

        Evento venezia_lecce = new Evento("venezia_lecce", LocalDate.of(2026, 8, 22), "prima giornata Serie A", TipoEvento.PUBBLICO, 11150);
        Evento torino_milan = new Evento("torino_milan", LocalDate.of(2026, 8, 22), "prima giornata Serie A", TipoEvento.PUBBLICO, 28177);
        Evento udinese_como = new Evento("udinese_como", LocalDate.of(2026, 8, 22), "prima giornata Serie A", TipoEvento.PUBBLICO, 25144);
        Evento inter_monza = new Evento("inter_monza", LocalDate.of(2026, 8, 22), "prima giornata Serie A", TipoEvento.PUBBLICO, 75817);
        Evento parma_cagliari = new Evento("parma_cagliari", LocalDate.of(2026, 8, 22), "prima giornata Serie A", TipoEvento.PUBBLICO, 22352);
        Evento frosinone_juventus = new Evento("frosinone-juventus", LocalDate.of(2026, 8, 22), "prima giornata Serie A", TipoEvento.PUBBLICO, 16227);

        eventsDAO.save(venezia_lecce);
        eventsDAO.save(torino_milan);
        eventsDAO.save(udinese_como);
        eventsDAO.save(inter_monza);
        eventsDAO.save(parma_cagliari);
        eventsDAO.save(frosinone_juventus);

        try {
            Evento trovato = eventsDAO.findById(5);
            System.out.println("Evento trovato: " + trovato.getTitolo());
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }


        try {
            eventsDAO.findByIdAndRemove(3);
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }


    }
}
