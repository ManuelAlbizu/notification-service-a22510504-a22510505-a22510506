package pt.ulusofona.cd.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ulusofona.cd.notification.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {}
