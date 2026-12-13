package br.com.posunipds.events.controller;

import br.com.posunipds.events.model.Conference;
import br.com.posunipds.events.service.IConferenceSerice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class ConferenceController {

    private final IConferenceSerice conferenceService;

    public ConferenceController(IConferenceSerice conferenceService) {
        this.conferenceService = conferenceService;
    }

    @PostMapping("/conferences")
    public ResponseEntity<Conference> addSession(@RequestBody Conference conference) {
        return ResponseEntity.status(201).body(conferenceService.addConference(conference));
    }

    @GetMapping("/conferences")
    public ResponseEntity<List<Conference>> getAllConferences() {
        return ResponseEntity.ok(conferenceService.getAllConferences());
    }

    @GetMapping("/conferences/{id}")
    public ResponseEntity<Conference> getConferenceById(@PathVariable Integer id) {
        return ResponseEntity.ok(conferenceService.getConferenceById(id));
    }
}