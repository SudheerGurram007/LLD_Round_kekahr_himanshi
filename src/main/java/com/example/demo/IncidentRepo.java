package com.example.demo;

import java.util.List;

public interface IncidentRepo {
    Incident save(Incident incident);

    Incident findById(String id);

    List<Incident> findAll(IncidentStatus status);
}
