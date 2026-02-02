package com.firdose.linkedinProject.connectionService.controller;

import com.firdose.linkedinProject.connectionService.entity.Person;
import com.firdose.linkedinProject.connectionService.service.ConnectionsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
public class ConnectionController {

    private final ConnectionsService connectionsService;

    @GetMapping(path = "/{userId}/first-degree")
    public ResponseEntity<List<Person>> getFirstDegreeConnections(Long userId) {
        List<Person> connections = connectionsService.getFirstDegreeConnections(userId);
        return ResponseEntity.ok(connections);
    }
}
