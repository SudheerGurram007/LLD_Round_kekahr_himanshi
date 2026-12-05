package com.example.demo;

import java.awt.*;
import java.util.ArrayList;

public class IncidentService {

    private final IncidentRepository repo;
    private final NotificationClient client;

    public IncidentService( IncidentRepository repo, NotificationClient client){

    }
    public IncidentResponse create(CreateIncidentRequest request) {
       Incident incident = new Incident(.....);
       repo.save(incident);
       if( inciden severity == CRTICal){
           client.notify(incident);
       }

       if( warn){
           // update
       }

       if( info){
           // need not
       }

       return IncidentResponse.from(incident);
    }

    public IncidentResponse get(String id) {

    }

    public IncidentResponse acknowledge(String id) {
          // fetch incident
        // mark it resovled using method ion incident class
        // save
        // return reponse
    }

    public IncidentResponse close(String id) {
    }

    public List<IncidentResponse> list(IncidentStatus status){
        List<Incident> incidentList = repo.findAll(status);
        java.util.List<IncidentResponse> responses = new ArrayList<IncidentResponse>();

        for ( Incident incident : incidentList){
            responses.add(IncidentResponse.from(incident));
        }
        return responses;
    }
}
