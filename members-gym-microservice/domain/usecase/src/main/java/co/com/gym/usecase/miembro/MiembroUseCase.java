package co.com.gym.usecase.miembro;

import co.com.gym.model.miembro.Miembro;
import co.com.gym.model.miembro.gateways.MiembroRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class MiembroUseCase {
    private final MiembroRepository miembroRepository;

    public Miembro saveMiembro(Miembro miembro) {
        return miembroRepository.save(miembro);
    }

    public List<Miembro> findAllMiembros() {
        return miembroRepository.findAll();
    }
}
