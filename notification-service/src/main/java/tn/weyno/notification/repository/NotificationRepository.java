package tn.weyno.notification.repository;

import tn.weyno.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findAllByOrderByDateCreationDesc();
    List<Notification> findByLigneIdOrderByDateCreationDesc(Long ligneId);
}
