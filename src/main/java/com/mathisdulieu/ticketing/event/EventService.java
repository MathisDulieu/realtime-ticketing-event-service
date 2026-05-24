package com.mathisdulieu.ticketing.event;

import com.mathisdulieu.ticketing.library.core.utils.UuidService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final UuidService uuidService;

    public void createEvent(final EventRequest eventRequest) {
        final Event event = Event.builder()
            .id(uuidService.generateUuid())
            .name(eventRequest.name())
            .description(eventRequest.description())
            .build();

        eventRepository.save(event);
        log.info("Event created: id={}", event.id());
    }

    public Event getEvent(final String eventId) {
        return eventRepository.findById(eventId)
            .orElseThrow(() -> new RuntimeException("Event not found for id: " + eventId));
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public void deleteEvent(final String eventId) {
        eventRepository.deleteById(eventId);
        log.info("Event deleted: id={}", eventId);
    }
}
