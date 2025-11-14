package com.example.event_service.controller;

import com.example.event_service.model.Event;
import com.example.event_service.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    // GET /events  -> list all
    @GetMapping
    public List<Event> getAllEvents() {
        return service.getAllEvents();
    }

    // GET /events/{id} -> single event
    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        Optional<Event> opt = service.getEventById(id);
        return opt.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    // POST /events  -> create new event
    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        Event created = service.createEvent(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // POST /events/{id}/reserve -> reserve 1 seat
    @PostMapping("/{id}/reserve")
    public ResponseEntity<Event> reserveSeat(@PathVariable Long id) {
        Optional<Event> opt = service.reserveSeat(id);
        if (opt.isEmpty()) {
            // Either no event or no seats
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.ok(opt.get());
    }

    // POST /events/{id}/release -> release 1 seat
    @PostMapping("/{id}/release")
    public ResponseEntity<Event> releaseSeat(@PathVariable Long id) {
        Optional<Event> opt = service.releaseSeat(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(opt.get());
    }
}