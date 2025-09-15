package co.analisys.gimnasio.service;

import co.analisys.gimnasio.model.Equipo;
import co.analisys.gimnasio.repository.EquipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EquipoService {

    private final EquipoRepository equipoRepository;

    public List<Equipo> getAllEquipos() {
        return equipoRepository.findAll();
    }

    public Optional<Equipo> getEquipoById(Long id) {
        return equipoRepository.findById(id);
    }

    public Equipo saveEquipo(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    public Optional<Equipo> updateEquipo(Long id, Equipo equipoDetails) {
        return equipoRepository.findById(id)
                .map(existingEquipo -> {
                    existingEquipo.setNombre(equipoDetails.getNombre());
                    existingEquipo.setDescripcion(equipoDetails.getDescripcion());
                    existingEquipo.setCantidad(equipoDetails.getCantidad());
                    return equipoRepository.save(existingEquipo);
                });
    }

    public boolean deleteEquipo(Long id) {
        if (equipoRepository.existsById(id)) {
            equipoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Equipo> searchEquipos(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return getAllEquipos();
        }
        return equipoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Equipo> getEquiposDisponibles() {
        return equipoRepository.findByCantidadGreaterThan(0);
    }
} 