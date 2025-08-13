package adeo.leroymerlin.cdp;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EventServiceTest {

    @Autowired
    EntityManager em;


    @Autowired
    private EventRepository eventRepository;
    private EventService eventService;

    @BeforeEach
    public void initialisation() {
        eventService = new EventService(eventRepository) ;
    }

    @Test
    public void checkIfDataIsExisting() {
        assertThat(eventService.getEvents().isEmpty()).isFalse();
    }

    @Test
    public void checkIfDataCanByFind() {
        Event event = eventService.getEvents().getFirst();
        List<Event> eventList = eventService.getEvents();
        assertThat(eventList.contains(event)).isTrue();
    }

    @Test
    public void checkIfDataCanByDeleted() {
        Event eventToDelete = eventService.getEvents().getFirst();
        eventService.delete(eventToDelete.getId());
        List<Event> eventList = eventService.getEvents();
        assertThat(eventList.contains(eventToDelete)).isFalse();
    }


    @Test
    public void checkIfDataCanBeUpdated() {
        String commentToAdd = "testing comment";
        Event eventToModify = eventService.getEvents().getFirst();
        assertThat(eventToModify.getComment()).isBlank();
        eventToModify.setComment(commentToAdd);
        em.clear();

        eventService.update(eventToModify.getId(), eventToModify);
        Event eventModified = eventService.getEvents().getFirst();
        assertThat(eventModified.getComment()).isEqualTo(commentToAdd);
    }

    @Test
    public void checkIfEventsAreFiltered() {
        String filterOneOccurrence = "Wa";
        String filterThreeOccurrence = "Ca";
        List<Event> eventsFiltered = eventService.getFilteredEvents(filterOneOccurrence);
        assertThat(eventsFiltered.size()).isEqualTo(1) ;

        eventsFiltered = eventService.getFilteredEvents(filterThreeOccurrence);
        assertThat(eventsFiltered.size()).isEqualTo(3) ;
    }

}
