package apt.salvadorquispe.rest;

import apt.salvadorquispe.model.Telefono;
import apt.salvadorquispe.service.TelefonoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/telefonos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Teléfonos", description = "API reactiva para gestión de teléfonos móviles")
public class TelefonoController {
    
    private final TelefonoService telefonoService;
    
    @GetMapping
    @Operation(summary = "Obtener todos los teléfonos")
    public Flux<Telefono> obtenerTodos() {
        return telefonoService.obtenerTodos();
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener teléfono por ID")
    public Mono<Telefono> obtenerPorId(@PathVariable Long id) {
        return telefonoService.obtenerPorId(id);
    }
    
    @GetMapping("/buscar")
    @Operation(summary = "Buscar teléfonos por nombre")
    public Flux<Telefono> buscarPorNombre(@RequestParam String nombre) {
        return telefonoService.buscarPorNombre(nombre);
    }
    
    @GetMapping("/activos")
    @Operation(summary = "Obtener teléfonos activos")
    public Flux<Telefono> obtenerActivos() {
        return telefonoService.obtenerActivos();
    }
    
    @GetMapping("/marca/{marca}")
    @Operation(summary = "Obtener teléfonos por marca")
    public Flux<Telefono> obtenerPorMarca(@PathVariable String marca) {
        return telefonoService.obtenerPorMarca(marca);
    }
    
    @GetMapping("/sistema/{sistemaOperativo}")
    @Operation(summary = "Obtener teléfonos por sistema operativo")
    public Flux<Telefono> obtenerPorSistemaOperativo(@PathVariable String sistemaOperativo) {
        return telefonoService.obtenerPorSistemaOperativo(sistemaOperativo);
    }
    
    @GetMapping("/5g")
    @Operation(summary = "Obtener teléfonos con 5G")
    public Flux<Telefono> obtenerCon5g() {
        return telefonoService.obtenerCon5g();
    }
    
    @GetMapping("/precio")
    @Operation(summary = "Obtener teléfonos por rango de precio")
    public Flux<Telefono> obtenerPorRangoPrecio(
            @RequestParam Double min,
            @RequestParam Double max) {
        return telefonoService.obtenerPorRangoPrecio(min, max);
    }
    
    @GetMapping("/ram/{ramGb}")
    @Operation(summary = "Obtener teléfonos con RAM mínima")
    public Flux<Telefono> obtenerPorRamMinima(@PathVariable Integer ramGb) {
        return telefonoService.obtenerPorRamMinima(ramGb);
    }
    
    @GetMapping("/almacenamiento/{almacenamientoGb}")
    @Operation(summary = "Obtener teléfonos con almacenamiento mínimo")
    public Flux<Telefono> obtenerPorAlmacenamientoMinimo(@PathVariable Integer almacenamientoGb) {
        return telefonoService.obtenerPorAlmacenamientoMinimo(almacenamientoGb);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear nuevo teléfono")
    public Mono<Telefono> crear(@Valid @RequestBody Telefono telefono) {
        return telefonoService.crear(telefono);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar teléfono")
    public Mono<Telefono> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Telefono telefono) {
        return telefonoService.actualizar(id, telefono);
    }
    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar teléfono")
    public Mono<Void> eliminar(@PathVariable Long id) {
        return telefonoService.eliminar(id);
    }
    
    @PatchMapping("/{id}/desactivar")
    @Operation(summary = "Desactivar teléfono")
    public Mono<Telefono> desactivar(@PathVariable Long id) {
        return telefonoService.desactivar(id);
    }
}
