package co.analisys.gimnasio.controller;

import co.analisys.gimnasio.dto.ErrorResponse;
import co.analisys.gimnasio.model.Equipo;
import co.analisys.gimnasio.service.EquipoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/equipos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Equipos", description = "Gestión de equipos del gimnasio")
public class EquipoController {

    private final EquipoService equipoService;

    @Operation(
            summary = "Obtener todos los equipos",
            description = "Devuelve la lista completa de equipos registrados.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de equipos obtenida correctamente"),
                    @ApiResponse(responseCode = "401", description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "403", description = "Prohibido",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<Equipo>> getAllEquipos() {
        List<Equipo> equipos = equipoService.getAllEquipos();
        return ResponseEntity.ok(equipos);
    }

    @Operation(
            summary = "Obtener equipo por ID",
            description = "Devuelve un equipo específico según su identificador.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Equipo encontrado"),
                    @ApiResponse(responseCode = "404", description = "Equipo no encontrado"),
                    @ApiResponse(responseCode = "401", description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "403", description = "Prohibido",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Equipo> getEquipoById(@PathVariable Long id) {
        Optional<Equipo> equipo = equipoService.getEquipoById(id);
        return equipo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Crear un nuevo equipo",
            description = "Permite registrar un nuevo equipo en el sistema.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Equipo creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Solicitud inválida"),
                    @ApiResponse(responseCode = "401", description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "403", description = "Prohibido",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Equipo> createEquipo(@Valid @RequestBody Equipo equipo) {
        Equipo savedEquipo = equipoService.saveEquipo(equipo);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEquipo);
    }

    @Operation(
            summary = "Actualizar equipo",
            description = "Permite actualizar los datos de un equipo existente.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Equipo actualizado correctamente"),
                    @ApiResponse(responseCode = "404", description = "Equipo no encontrado"),
                    @ApiResponse(responseCode = "400", description = "Solicitud inválida"),
                    @ApiResponse(responseCode = "401", description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "403", description = "Prohibido",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Equipo> updateEquipo(@PathVariable Long id, @Valid @RequestBody Equipo equipo) {
        Optional<Equipo> updatedEquipo = equipoService.updateEquipo(id, equipo);
        return updatedEquipo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Eliminar equipo",
            description = "Permite eliminar un equipo existente por su identificador.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Equipo eliminado correctamente"),
                    @ApiResponse(responseCode = "404", description = "Equipo no encontrado"),
                    @ApiResponse(responseCode = "401", description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "403", description = "Prohibido",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteEquipo(@PathVariable Long id) {
        boolean deleted = equipoService.deleteEquipo(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @Operation(
            summary = "Buscar equipos por nombre",
            description = "Devuelve una lista de equipos que coincidan con el nombre proporcionado.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente"),
                    @ApiResponse(responseCode = "401", description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "403", description = "Prohibido",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @GetMapping("/search")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<Equipo>> searchEquipos(@RequestParam(required = false) String nombre) {
        List<Equipo> equipos = equipoService.searchEquipos(nombre);
        return ResponseEntity.ok(equipos);
    }

    @Operation(
            summary = "Obtener equipos disponibles",
            description = "Devuelve una lista de los equipos que actualmente están disponibles para uso.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de equipos disponibles obtenida"),
                    @ApiResponse(responseCode = "401", description = "No autorizado",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "403", description = "Prohibido",
                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @GetMapping("/disponibles")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<Equipo>> getEquiposDisponibles() {
        List<Equipo> equipos = equipoService.getEquiposDisponibles();
        return ResponseEntity.ok(equipos);
    }

}
