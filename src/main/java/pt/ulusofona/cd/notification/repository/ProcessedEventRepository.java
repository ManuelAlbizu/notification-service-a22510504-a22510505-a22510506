package pt.ulusofona.cd.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ulusofona.cd.notification.model.ProcessedEvent;
import pt.ulusofona.cd.notification.model.ProcessedEventId;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEvent, ProcessedEventId> {}
