package adeo.leroymerlin.cdp;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getEvents() {
        return eventRepository.findAll();
    }

    public void delete(Long id) {
        eventRepository.deleteById(id);
    }

    public List<Event> getFilteredEvents(String query) {
        List<Event> events = eventRepository.findAll();
        // Filter the events list in pure JAVA here

        if (query == null || query.isEmpty())
            return events;

        String queryToLowerCase = query.toLowerCase();

        return eventRepository.findAll().stream()
                .filter(event -> event.getBands() != null && event.haveBandMemberWithQuery(queryToLowerCase)).toList();
    }

    @Transactional()
    public void update(Long id, Event modifiedEvent) {
        Optional<Event> optionalEvent = eventRepository.findById(id) ;
        optionalEvent.ifPresent(event -> {
            event.setNbStars(modifiedEvent.getNbStars());
            event.setComment(modifiedEvent.getComment());
            eventRepository.save(event);
        });
    }
}
