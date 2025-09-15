package co.com.gym.service;

import co.com.gym.model.pago.Pago;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class PagoService {

    private static final Logger log = LoggerFactory.getLogger(PagoService.class);

    @RabbitListener(queues = "pagos-queue")
    public void procesarPago(Pago pago) {
        try {
            if (!procesoPagoExitoso(pago)) {
                throw new RuntimeException("Fallo en el procesamiento del pago");
            }
            log.info("Pago procesado OK: id={}, miembroId={}, monto={}", pago.getId(), pago.getMiembroId(), pago.getMonto());
        } catch (Exception e) {
            log.warn("Pago fallido, irá a DLQ: miembroId={}, monto={}", pago != null ? pago.getMiembroId() : null, pago != null ? pago.getMonto() : null);
            throw new AmqpRejectAndDontRequeueException("Error en el pago, enviando a DLQ", e);
        }
    }

    private boolean procesoPagoExitoso(Pago pago) {
        return pago != null && pago.getMonto() != null && pago.getMonto() > 0;
    }
}


