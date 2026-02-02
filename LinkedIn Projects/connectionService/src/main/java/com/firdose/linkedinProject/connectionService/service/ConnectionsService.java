package com.firdose.linkedinProject.connectionService.service;


import com.firdose.linkedinProject.connectionService.entity.Person;
import com.firdose.linkedinProject.connectionService.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ConnectionsService {

    private final PersonRepository personRepository;

    public List<Person> getFirstDegreeConnections(Long userId) {
        log.info("Getting first degree connections for userId: {}", userId);
        return personRepository.getFirstDegreeConnection(userId);
    }
}
