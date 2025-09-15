package co.analisys.gimnasio;

import co.analisys.gimnasio.model.Equipo;
import co.analisys.gimnasio.repository.EquipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final EquipoRepository equipoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Cargar datos de ejemplo de equipos
        if (equipoRepository.count() == 0) {
            cargarEquiposEjemplo();
        }
    }

    private void cargarEquiposEjemplo() {
        Equipo equipo1 = new Equipo();
        equipo1.setNombre("Mancuernas");
        equipo1.setDescripcion("Mancuernas de diferentes pesos para entrenamiento de fuerza");
        equipo1.setCantidad(50);
        equipoRepository.save(equipo1);

        Equipo equipo2 = new Equipo();
        equipo2.setNombre("Bicicletas Estáticas");
        equipo2.setDescripcion("Bicicletas estáticas para cardio");
        equipo2.setCantidad(20);
        equipoRepository.save(equipo2);

        Equipo equipo3 = new Equipo();
        equipo3.setNombre("Cintas de Correr");
        equipo3.setDescripcion("Cintas de correr eléctricas");
        equipo3.setCantidad(15);
        equipoRepository.save(equipo3);

        Equipo equipo4 = new Equipo();
        equipo4.setNombre("Bancos de Pesas");
        equipo4.setDescripcion("Bancos ajustables para ejercicios de pecho y espalda");
        equipo4.setCantidad(10);
        equipoRepository.save(equipo4);

        Equipo equipo5 = new Equipo();
        equipo5.setNombre("Pelotas de Yoga");
        equipo5.setDescripcion("Pelotas de yoga de diferentes tamaños");
        equipo5.setCantidad(30);
        equipoRepository.save(equipo5);

        System.out.println("Datos de equipos cargados exitosamente");
    }
} 