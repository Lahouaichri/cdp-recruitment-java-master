package adeo.leroymerlin.cdp;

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
}
