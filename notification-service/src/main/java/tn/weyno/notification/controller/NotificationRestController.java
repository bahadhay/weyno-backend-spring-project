package tn.weyno.notification.controller;

import lombok.AllArgsConstructor;
import tn.weyno.notification.entity.Notification;
import tn.weyno.notification.repository.NotificationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@AllArgsConstructor
public class NotificationRestController {

    private final NotificationRepository notificationRepository;

    @GetMapping
    public List<Notification> getAll() { return notificationRepository.findAllByOrderByDateCreationDesc(); }

    @GetMapping("/ligne/{ligneId}")
    public List<Notification> getByLigne(@PathVariable Long ligneId) {
        return notificationRepository.findByLigneIdOrderByDateCreationDesc(ligneId);
    }
}
