package adeo.leroymerlin.cdp;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EventControllerTest {
    @Autowired
    EntityManager em;

    @Autowired
    private EventRepository eventRepository;
    private EventController eventController;

    @BeforeEach
    public void initialisation() {
        EventService eventService = new EventService(eventRepository);
        eventController = new EventController(eventService);
    }

    @Test
    public void checkIfDataIsExisting() {
        assertThat(eventController.findEvents().isEmpty()).isFalse();
    }

    @Test
    public void checkIfDataCanByFind() {
        Event event = eventController.findEvents().getFirst();
        List<Event> eventList = eventController.findEvents();
        assertThat(eventList.contains(event)).isTrue();
    }

    @Test
    public void checkIfDataCanByDeleted() {
        Event eventToDelete = eventController.findEvents().getFirst();
        eventController.deleteEvent(eventToDelete.getId());
        List<Event> eventList = eventController.findEvents();
        assertThat(eventList.contains(eventToDelete)).isFalse();
    }

    @Test
    public void checkIfDataCanBeUpdated() {
        String commentToAdd = "testing comment";
        Event eventToModify = eventController.findEvents().getFirst();
        assertThat(eventToModify.getComment()).isBlank();
        eventToModify.setComment(commentToAdd);
        em.clear();

        eventController.updateEvent(eventToModify.getId(), eventToModify);
        Event eventModified = eventController.findEvents().getFirst();
        assertThat(eventModified.getComment()).isEqualTo(commentToAdd);
    }

    @Test
    public void checkIfEventsAreFiltered() {
        String filterOneOccurrence = "Wa";
        String filterThreeOccurrence = "Ca";
        List<Event> eventsFiltered = eventController.findEvents(filterOneOccurrence);
        assertThat(eventsFiltered.size()).isEqualTo(1) ;

        eventsFiltered = eventController.findEvents(filterThreeOccurrence);
        assertThat(eventsFiltered.size()).isEqualTo(3) ;
    }
}
