package adeo.leroymerlin.cdp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EventRepositoryTest {

    @Autowired
    private EventRepository eventRepository;


    @Test
    public void checkIfDataIsExisting() {
        assertThat(eventRepository.findAll().isEmpty()).isFalse();
    }

    @Test
    public void checkIfDataCanByFind() {
        Event event = eventRepository.findAll().getFirst();
        List<Event> eventList = eventRepository.findAll();
        assertThat(eventList.contains(event)).isTrue();
    }

    @Test
    public void checkIfDataCanByDeleted() {
        Event eventToDelete = eventRepository.findAll().getFirst();
        eventRepository.deleteById(eventToDelete.getId());
        List<Event> eventList = eventRepository.findAll();
        assertThat(eventList.contains(eventToDelete)).isFalse();
    }
}
