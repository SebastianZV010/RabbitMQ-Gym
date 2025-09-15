package co.analisys.gimnasio.service;

import co.analisys.gimnasio.model.Equipo;
import co.analisys.gimnasio.model.Equipo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ClasesHorarioConsumer {
    private static final Logger log = LoggerFactory.getLogger(ClasesHorarioConsumer.class);

    @RabbitListener(queues = "clases.horarios.equipos")
    public void recibirActualizacionHorario(Object clase) {
        log.info("[Equipos] Actualización de clase recibida: {}", clase);
        // Aquí podrías coordinar reservas de equipos según el horario
    }
}


