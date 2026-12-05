package com.example.demo;

import java.time.Instant;
import java.util.UUID;

public class Incident {

    private final String id;
    private final String serviceId;
    private final Severity severity;
    private final String title;
    private final String description;
    private final Instant createdAt;
    private final Instant resolvedAt;
    private final String deduplicationKey;
    private IncidentStatus status;
    private NotificationStatus notificationStatus;
    private String failureReason;

    public Incident(String serviceId, Severity severity, String title, String description, String deduplicationKey){
        this.id = UUID.randomUUID().toString();
        this.serviceId = serviceId;
        this.title = title;
        this.description = description;
        this.createdAt = Instant.now();
        this.status = status;
        this.notificationStatus = NotificationStatus.NOT_REQUIRED;
        this.deduplicationKey = deduplicationKey;

    }

    public void acknowledge() {
        // aN INCIDENT needs to be acknowldged.
        // if it is only open incident accept and acknowledge.
        // change status of icnident and record time
    }

    public void resolve() {
        // resolve only if incident is acknowledged
        // uodate state of incident
        // record resolved time
    }

    public void close(){
        // close incident after resolution.
    }





}
