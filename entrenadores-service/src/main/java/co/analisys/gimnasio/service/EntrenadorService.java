package co.analisys.gimnasio.service;

import co.analisys.gimnasio.controller.EntrenadorController;
import co.analisys.gimnasio.model.Entrenador;
import co.analisys.gimnasio.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class EntrenadorService {
    private final EntrenadorRepository repository;

    public EntrenadorService(EntrenadorRepository repository) {
        this.repository = repository;
    }

    public List<Entrenador> findAll() {
        return repository.findAll(); }
    public Entrenador save(Entrenador e) { return repository.save(e); }
}