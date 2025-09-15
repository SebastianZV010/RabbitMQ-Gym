package co.analisys.gimnasio.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificacionConsumer {
    private static final Logger log = LoggerFactory.getLogger(NotificacionConsumer.class);

    public static class NotificacionDTO {
        public String usuarioId;
        public String mensaje;
        public NotificacionDTO() {}
    }

    @RabbitListener(queues = "notificacion.queue")
    public void recibirNotificacion(NotificacionDTO notificacion) {
        log.info("[Entrenadores] Notificación recibida: usuarioId={}, mensaje={}", notificacion.usuarioId, notificacion.mensaje);
    }
}


