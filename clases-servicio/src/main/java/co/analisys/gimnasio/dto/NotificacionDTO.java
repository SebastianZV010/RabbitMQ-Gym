package co.analisys.gimnasio.dto;

import java.io.Serializable;

public class NotificacionDTO implements Serializable {
    private String usuarioId;
    private String mensaje;

    public NotificacionDTO() {}

    public NotificacionDTO(String usuarioId, String mensaje) {
        this.usuarioId = usuarioId;
        this.mensaje = mensaje;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}


