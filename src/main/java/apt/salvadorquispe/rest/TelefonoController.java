package apt.salvadorquispe.rest;

import apt.salvadorquispe.model.Telefono;
import apt.salvadorquispe.service.TelefonoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/telefonos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Teléfonos", description = "API para gestión de teléfonos móviles")
public class TelefonoController {
    
    private final TelefonoService telefonoService;
    
    @GetMapping
    @Operation(summary = "Obtener todos los teléfonos")
    public ResponseEntity<List<Telefono>> obtenerTodos() {
        return ResponseEntity.ok(telefonoService.obtenerTodos());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener teléfono por ID")
    public ResponseEntity<Telefono> obtenerPorId(@PathVariable String id) {
        return telefonoService.obtenerPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/buscar")
    @Operation(summary = "Buscar teléfonos por nombre")
    public ResponseEntity<List<Telefono>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(telefonoService.buscarPorNombre(nombre));
    }
    
    @GetMapping("/activos")
    @Operation(summary = "Obtener teléfonos activos")
    public ResponseEntity<List<Telefono>> obtenerActivos() {
        return ResponseEntity.ok(telefonoService.obtenerActivos());
    }
    
    @GetMapping("/marca/{marca}")
    @Operation(summary = "Obtener teléfonos por marca")
    public ResponseEntity<List<Telefono>> obtenerPorMarca(@PathVariable String marca) {
        return ResponseEntity.ok(telefonoService.obtenerPorMarca(marca));
    }
    
    @GetMapping("/sistema/{sistemaOperativo}")
    @Operation(summary = "Obtener teléfonos por sistema operativo")
    public ResponseEntity<List<Telefono>> obtenerPorSistemaOperativo(@PathVariable String sistemaOperativo) {
        return ResponseEntity.ok(telefonoService.obtenerPorSistemaOperativo(sistemaOperativo));
    }
    
    @GetMapping("/5g")
    @Operation(summary = "Obtener teléfonos con 5G")
    public ResponseEntity<List<Telefono>> obtenerCon5g() {
        return ResponseEntity.ok(telefonoService.obtenerCon5g());
    }
    
    @GetMapping("/precio")
    @Operation(summary = "Obtener teléfonos por rango de precio")
    public ResponseEntity<List<Telefono>> obtenerPorRangoPrecio(
            @RequestParam Double min,
            @RequestParam Double max) {
        return ResponseEntity.ok(telefonoService.obtenerPorRangoPrecio(min, max));
    }
    
    @GetMapping("/ram/{ramGb}")
    @Operation(summary = "Obtener teléfonos con RAM mínima")
    public ResponseEntity<List<Telefono>> obtenerPorRamMinima(@PathVariable Integer ramGb) {
        return ResponseEntity.ok(telefonoService.obtenerPorRamMinima(ramGb));
    }
    
    @GetMapping("/almacenamiento/{almacenamientoGb}")
    @Operation(summary = "Obtener teléfonos con almacenamiento mínimo")
    public ResponseEntity<List<Telefono>> obtenerPorAlmacenamientoMinimo(@PathVariable Integer almacenamientoGb) {
        return ResponseEntity.ok(telefonoService.obtenerPorAlmacenamientoMinimo(almacenamientoGb));
    }
    
    @PostMapping
    @Operation(summary = "Crear nuevo teléfono")
    public ResponseEntity<Telefono> crear(@Valid @RequestBody Telefono telefono) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(telefonoService.crear(telefono));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar teléfono")
    public ResponseEntity<Telefono> actualizar(
            @PathVariable String id,
            @Valid @RequestBody Telefono telefono) {
        try {
            return ResponseEntity.ok(telefonoService.actualizar(id, telefono));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar teléfono")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        telefonoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/desactivar")
    @Operation(summary = "Desactivar teléfono")
    public ResponseEntity<Void> desactivar(@PathVariable String id) {
        try {
            telefonoService.desactivar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
