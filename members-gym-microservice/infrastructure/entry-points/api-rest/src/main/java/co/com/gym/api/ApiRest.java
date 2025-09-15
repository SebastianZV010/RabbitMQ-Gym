package co.com.gym.api;
import co.com.gym.model.miembro.Miembro;
import co.com.gym.model.pago.Pago;
import co.com.gym.api.dto.NotificacionDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import co.com.gym.usecase.miembro.MiembroUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * API Rest controller.
 * 
 * Example of how to declare and use a use case:
 * <pre>
 * private final MyUseCase useCase;
 * 
 * public String commandName() {
 *     return useCase.execute();
 * }
 * </pre>
 */
@RestController
@RequestMapping(value = "/api/v1", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class ApiRest {

    private final MiembroUseCase miembroUseCase;
    private final RabbitTemplate rabbitTemplate;


    @PostMapping(path = "/miembro")
    public Miembro saveMiembro(@RequestBody Miembro miembro) {
        Miembro saved = miembroUseCase.saveMiembro(miembro);
        NotificacionDTO noti = new NotificacionDTO(saved.getId(), "Nueva inscripción: " + (saved.getId() != null ? saved.getId() : "sin-id"));
        rabbitTemplate.convertAndSend("notificacion.exchange", "notificacion.routingkey", noti);
        return saved;
    }

    @GetMapping(path = "/miembros")
    public List<Miembro> getMiembros() {
        return miembroUseCase.findAllMiembros();
    }

    @PostMapping(path = "/pagos")
    public String enviarPago(@RequestBody Pago pago) {
        rabbitTemplate.convertAndSend("", "pagos-queue", pago);
        return "Pago enviado";
    }
}
