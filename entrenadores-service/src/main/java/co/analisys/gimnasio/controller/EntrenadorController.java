package co.analisys.gimnasio.controller;

import co.analisys.gimnasio.dto.ErrorResponse;
import co.analisys.gimnasio.model.Entrenador;
import co.analisys.gimnasio.service.EntrenadorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entrenadores")
@Tag(name = "Entrenadores", description = "Gestión de entrenadores del gimnasio")
public class EntrenadorController {

    private final EntrenadorService service;

    public EntrenadorController(EntrenadorService service) {
        this.service = service;
    }

    @Operation(summary = "Obtener todos los entrenadores",
            description = "Devuelve la lista completa de entrenadores (solo administradores).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Listado de entrenadores",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Entrenador.class)))),
            @ApiResponse(responseCode = "401", description = "No autenticado (token inválido o expirado)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "No autorizado (requiere rol ADMIN)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<Entrenador> getAll() {
        return service.findAll();
    }

    @Operation(summary = "Crear un nuevo entrenador",
            description = "Registra un nuevo entrenador en el sistema (solo administradores).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Entrenador creado exitosamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Entrenador.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado (token inválido o expirado)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "No autorizado (requiere rol ADMIN)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Entrenador create(@RequestBody Entrenador e) {
        return service.save(e);
    }
}
