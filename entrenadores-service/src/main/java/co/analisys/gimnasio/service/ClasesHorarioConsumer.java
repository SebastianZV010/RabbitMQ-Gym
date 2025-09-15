package co.analisys.gimnasio.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ClasesHorarioConsumer {
    private static final Logger log = LoggerFactory.getLogger(ClasesHorarioConsumer.class);

    @RabbitListener(queues = "clases.horarios.entrenadores")
    public void recibirActualizacionHorario(Object clase) {
        log.info("[Entrenadores] Actualización de clase recibida: {}", clase);
        // Aquí podrías actualizar caches internas o disparar lógica de sincronización
    }
}


