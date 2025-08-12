package adeo.leroymerlin.cdp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EventControllerTest {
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
}
