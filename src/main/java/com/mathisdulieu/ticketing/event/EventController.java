package com.mathisdulieu.ticketing.event;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping
    @Operation(summary = "Create event", description = "Creates a new event")
    @ApiResponse(responseCode = "200", description = "Event created successfully")
    public ResponseEntity<String> createEvent(@RequestBody final EventRequest eventRequest) {
        log.debug("Received request: POST /api/v1/events");
        eventService.createEvent(eventRequest);
        return ResponseEntity.ok("Event created");
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get event", description = "Returns an event by id")
    @ApiResponse(responseCode = "200", description = "OK")
    public ResponseEntity<Event> getEvent(@PathVariable final String id) {
        log.debug("Received request: GET /api/v1/events/{}", id);
        return ResponseEntity.ok(eventService.getEvent(id));
    }

    @GetMapping
    @Operation(summary = "Get all events", description = "Returns all events")
    @ApiResponse(responseCode = "200", description = "OK")
    public ResponseEntity<List<Event>> getAllEvents() {
        log.debug("Received request: GET /api/v1/events");
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete event", description = "Deletes an event by id")
    @ApiResponse(responseCode = "200", description = "Event deleted successfully")
    public ResponseEntity<String> deleteEvent(@PathVariable final String id) {
        log.debug("Received request: DELETE /api/v1/events/{}", id);
        eventService.deleteEvent(id);
        return ResponseEntity.ok("Event deleted");
    }

}
