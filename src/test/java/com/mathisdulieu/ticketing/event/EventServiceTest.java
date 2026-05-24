package com.mathisdulieu.ticketing.event;

import com.mathisdulieu.ticketing.library.core.utils.UuidService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private UuidService uuidService;

    @InjectMocks
    private EventService eventService;

    @Test
    void shouldCreateEvent() {
        // Arrange
        EventRequest eventRequest = EventRequest.builder()
            .name("anyName")
            .description("anyDescription")
            .build();

        when(uuidService.generateUuid()).thenReturn("generatedUuid");

        // Act
        eventService.createEvent(eventRequest);

        // Assert
        Event expectedSavedEvent = Event.builder()
            .id("generatedUuid")
            .name("anyName")
            .description("anyDescription")
            .build();

        InOrder inOrder = inOrder(uuidService, eventRepository);
        inOrder.verify(uuidService).generateUuid();
        inOrder.verify(eventRepository).save(expectedSavedEvent);
        inOrder.verifyNoMoreInteractions();
    }

    @Test
    void shouldGetEvent() {
        // Arrange
        Event event = Event.builder()
            .id("event-id")
            .name("anyName")
            .description("anyDescription")
            .build();

        when(eventRepository.findById(anyString())).thenReturn(Optional.of(event));

        // Act
        Event foundEvent = eventService.getEvent("event-id");

        // Assert
        verify(eventRepository).findById("event-id");
        assertThat(foundEvent).isEqualTo(event);
    }

    @Test
    void shouldThrowRuntimeException_whenEventNotFound() {
        // Arrange
        when(eventRepository.findById("event-id")).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> eventService.getEvent("event-id"))
            .isInstanceOf(RuntimeException.class)
            .hasMessage("Event not found for id: event-id");
    }

    @Test
    void shouldGetAllEvents() {
        // Arrange
        List<Event> events = List.of(
            Event.builder().id("event-id-1").name("anyName1").description("anyDescription1").build(),
            Event.builder().id("event-id-2").name("anyName2").description("anyDescription2").build()
        );

        when(eventRepository.findAll()).thenReturn(events);

        // Act
        List<Event> foundEvents = eventService.getAllEvents();

        // Assert
        assertThat(foundEvents).isEqualTo(events);
    }

    @Test
    void shouldDeleteEvent() {
        // Arrange
        String eventId = "event-id";

        // Act
        eventService.deleteEvent(eventId);

        // Assert
        verify(eventRepository).deleteById(eventId);
    }

}
