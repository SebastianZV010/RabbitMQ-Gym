package co.com.gym.model.pago;

import java.io.Serializable;

public class Pago implements Serializable {
    private String id;
    private String miembroId;
    private Double monto;

    public Pago() {}

    public Pago(String id, String miembroId, Double monto) {
        this.id = id;
        this.miembroId = miembroId;
        this.monto = monto;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMiembroId() { return miembroId; }
    public void setMiembroId(String miembroId) { this.miembroId = miembroId; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
}


