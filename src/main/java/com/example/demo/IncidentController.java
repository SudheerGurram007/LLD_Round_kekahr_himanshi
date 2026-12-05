package com.example.demo;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService){
        this.incidentService = incidentService;
    }

    public ResponseEntity<IncidentResponse> create(CreateIncidentRequest request){
        return ResponseEntity.status(HttpStatusCode.CREATED)
                .body(incidentService.create(request));
    }

    // id as pth variable
    public IncidentResponse get(String id){
        return incidentService.get(id);
    }

    public IncidentResponse acknowledge(String id){
        return incidentService.acknowledge(id);
    }

    public IncidentResponse close(String id){
        return incidentService.close(id);
    }

    public IncidentResponse resolve(String id){
        return incidentService.resolve(id);
    }

    public List<IncidentResponse> list(IncidentStatus status){
        return incidentService.list(status);
    }




}
