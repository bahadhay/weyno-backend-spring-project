package tn.weyno.notification.listener;

import lombok.AllArgsConstructor;
import tn.weyno.notification.config.RabbitConfig;
import tn.weyno.notification.entity.Notification;
import tn.weyno.notification.event.VoyageEvent;
import tn.weyno.notification.repository.NotificationRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Consommateur RabbitMQ : à chaque message reçu, on CRÉE une notification en base
 * (exigence du prof : pas un simple affichage console).
 */
@Component
@AllArgsConstructor
public class VoyageEventListener {

    private final NotificationRepository notificationRepository;

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void recevoir(VoyageEvent event) {
        Notification n = new Notification();
        n.setLigneId(event.getLigneId());
        n.setType(event.getType());
        n.setDateCreation(LocalDateTime.now());
        if ("RETARD".equals(event.getType())) {
            n.setTitre("Retard ligne " + event.getLigneNumero());
            n.setMessage("Le bus " + event.getBusMatricule() + " de la ligne " + event.getLigneNumero()
                    + " a " + event.getMinutesRetard() + " min de retard.");
        } else {
            n.setTitre("Départ ligne " + event.getLigneNumero());
            n.setMessage("Le bus " + event.getBusMatricule() + " de la ligne " + event.getLigneNumero()
                    + " vient de partir.");
        }
        notificationRepository.save(n);
    }
}
