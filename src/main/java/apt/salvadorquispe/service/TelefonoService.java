package apt.salvadorquispe.service;

import apt.salvadorquispe.model.Telefono;
import apt.salvadorquispe.repository.TelefonoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TelefonoService {
    
    private final TelefonoRepository telefonoRepository;
    
    public Flux<Telefono> obtenerTodos() {
        return telefonoRepository.findAll();
    }
    
    public Mono<Telefono> obtenerPorId(Long id) {
        return telefonoRepository.findById(id);
    }
    
    public Flux<Telefono> buscarPorNombre(String nombre) {
        return telefonoRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    public Flux<Telefono> obtenerActivos() {
        return telefonoRepository.findByActivo(true);
    }
    
    public Flux<Telefono> obtenerPorMarca(String marca) {
        return telefonoRepository.findByMarca(marca);
    }
    
    public Flux<Telefono> obtenerPorSistemaOperativo(String sistemaOperativo) {
        return telefonoRepository.findBySistemaOperativo(sistemaOperativo);
    }
    
    public Flux<Telefono> obtenerCon5g() {
        return telefonoRepository.findByEs5g(true);
    }
    
    public Flux<Telefono> obtenerPorRangoPrecio(Double precioMin, Double precioMax) {
        return telefonoRepository.findByPrecioBetween(precioMin, precioMax);
    }
    
    public Flux<Telefono> obtenerPorRamMinima(Integer ramGb) {
        return telefonoRepository.findByRamGbGreaterThanEqual(ramGb);
    }
    
    public Flux<Telefono> obtenerPorAlmacenamientoMinimo(Integer almacenamientoGb) {
        return telefonoRepository.findByAlmacenamientoGbGreaterThanEqual(almacenamientoGb);
    }
    
    public Mono<Telefono> crear(Telefono telefono) {
        telefono.setFechaCreacion(LocalDateTime.now());
        return telefonoRepository.save(telefono);
    }
    
    public Mono<Telefono> actualizar(Long id, Telefono telefono) {
        return telefonoRepository.findById(id)
            .flatMap(telefonoExistente -> {
                telefonoExistente.setNombre(telefono.getNombre());
                telefonoExistente.setMarca(telefono.getMarca());
                telefonoExistente.setModelo(telefono.getModelo());
                telefonoExistente.setAlmacenamientoGb(telefono.getAlmacenamientoGb());
                telefonoExistente.setRamGb(telefono.getRamGb());
                telefonoExistente.setColor(telefono.getColor());
                telefonoExistente.setPrecio(telefono.getPrecio());
                telefonoExistente.setStock(telefono.getStock());
                telefonoExistente.setPantallaPulgadas(telefono.getPantallaPulgadas());
                telefonoExistente.setCamaraMp(telefono.getCamaraMp());
                telefonoExistente.setBateriaMah(telefono.getBateriaMah());
                telefonoExistente.setSistemaOperativo(telefono.getSistemaOperativo());
                telefonoExistente.setEs5g(telefono.getEs5g());
                telefonoExistente.setActivo(telefono.getActivo());
                telefonoExistente.setFechaLanzamiento(telefono.getFechaLanzamiento());
                telefonoExistente.setFechaActualizacion(LocalDateTime.now());
                return telefonoRepository.save(telefonoExistente);
            })
            .switchIfEmpty(Mono.error(new RuntimeException("Teléfono no encontrado")));
    }
    
    public Mono<Void> eliminar(Long id) {
        return telefonoRepository.deleteById(id);
    }
    
    public Mono<Telefono> desactivar(Long id) {
        return telefonoRepository.findById(id)
            .flatMap(telefono -> {
                telefono.setActivo(false);
                telefono.setFechaActualizacion(LocalDateTime.now());
                return telefonoRepository.save(telefono);
            })
            .switchIfEmpty(Mono.error(new RuntimeException("Teléfono no encontrado")));
    }
}
