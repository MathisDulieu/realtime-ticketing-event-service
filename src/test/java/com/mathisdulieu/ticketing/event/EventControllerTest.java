package com.mathisdulieu.ticketing.event;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ActiveProfiles("test")
@WebMvcTest(EventController.class)
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EventService eventService;

    @Test
    void shouldCreateEvent() throws Exception {
        // Arrange

        // Act
        ResultActions resultActions = mockMvc.perform(post("/api/v1/events")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                {
                    "name": "anyName",
                    "description": "anyDescription"
                }
                """));

        // Assert
        EventRequest expectedEventRequest = EventRequest.builder()
            .name("anyName")
            .description("anyDescription")
            .build();

        resultActions.andExpect(status().isOk());
        resultActions.andExpect(content().string("Event created"));
        verify(eventService).createEvent(expectedEventRequest);
    }

    @Test
    void shouldGetEvent() throws Exception {
        // Arrange
        Event event = Event.builder()
            .id("event-id")
            .name("anyName")
            .description("anyDescription")
            .build();

        when(eventService.getEvent("event-id")).thenReturn(event);

        // Act
        ResultActions resultActions = mockMvc.perform(get("/api/v1/events/{id}", "event-id"));

        // Assert
        resultActions.andExpect(status().isOk());
        resultActions.andExpect(content().json("""
            {
                "id": "event-id",
                "name": "anyName",
                "description": "anyDescription"
            }
            """));
    }

    @Test
    void shouldGetAllEvents() throws Exception {
        // Arrange
        List<Event> events = List.of(
            Event.builder().id("event-id-1").name("anyName1").description("anyDescription1").build(),
            Event.builder().id("event-id-2").name("anyName2").description("anyDescription2").build()
        );

        when(eventService.getAllEvents()).thenReturn(events);

        // Act
        ResultActions resultActions = mockMvc.perform(get("/api/v1/events"));

        // Assert
        resultActions.andExpect(status().isOk());
        resultActions.andExpect(content().json("""
            [
                {
                    "id": "event-id-1",
                    "name": "anyName1",
                    "description": "anyDescription1"
                },
                {
                    "id": "event-id-2",
                    "name": "anyName2",
                    "description": "anyDescription2"
                }
            ]
            """));
    }

    @Test
    void shouldDeleteEvent() throws Exception {
        // Arrange
        String eventId = "event-id";

        // Act
        ResultActions resultActions = mockMvc.perform(delete("/api/v1/events/{id}", eventId));

        // Assert
        resultActions.andExpect(status().isOk());
        resultActions.andExpect(content().string("Event deleted"));
        verify(eventService).deleteEvent(eventId);
    }

}
