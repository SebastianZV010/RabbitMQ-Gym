package co.com.gym.model.miembro;
import lombok.*;

import java.time.LocalDate;
import lombok.NoArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Miembro {
    private String id;
    private String nombre;
    private String email;
    private LocalDate fechaInscripcion;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
