package pt.ulusofona.cd.notification.service;

import org.springframework.stereotype.Service;
import pt.ulusofona.cd.notification.model.ProcessedEvent;
import pt.ulusofona.cd.notification.model.ProcessedEventId;
import pt.ulusofona.cd.notification.repository.ProcessedEventRepository;

import java.time.Instant;

@Service
public class IdempotencyService {

    private final ProcessedEventRepository repo;

    public IdempotencyService(ProcessedEventRepository repo) {
        this.repo = repo;
    }

    public boolean alreadyProcessed(String eventId, String eventType) {
        return repo.existsById(new ProcessedEventId(eventId, eventType));
    }

    public void markProcessed(String eventId, String eventType) {
        ProcessedEvent e = new ProcessedEvent();
        e.eventId = eventId;
        e.eventType = eventType;
        e.processedAt = Instant.now();
        repo.save(e);
    }
}
