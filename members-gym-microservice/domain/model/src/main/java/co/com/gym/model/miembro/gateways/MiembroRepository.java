package co.com.gym.model.miembro.gateways;

import co.com.gym.model.miembro.Miembro;

import java.util.List;

public interface MiembroRepository {
    public Miembro save(Miembro miembro);
    public List<Miembro> findAll();

}
