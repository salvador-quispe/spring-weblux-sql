package apt.salvadorquispe.service;

import apt.salvadorquispe.model.Telefono;
import apt.salvadorquispe.repository.TelefonoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TelefonoService {
    
    private final TelefonoRepository telefonoRepository;
    
    public List<Telefono> obtenerTodos() {
        return telefonoRepository.findAll();
    }
    
    public Optional<Telefono> obtenerPorId(String id) {
        return telefonoRepository.findById(id);
    }
    
    public List<Telefono> buscarPorNombre(String nombre) {
        return telefonoRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    public List<Telefono> obtenerActivos() {
        return telefonoRepository.findByActivo(true);
    }
    
    public List<Telefono> obtenerPorMarca(String marca) {
        return telefonoRepository.findByMarca(marca);
    }
    
    public List<Telefono> obtenerPorSistemaOperativo(String sistemaOperativo) {
        return telefonoRepository.findBySistemaOperativo(sistemaOperativo);
    }
    
    public List<Telefono> obtenerCon5g() {
        return telefonoRepository.findByEs5g(true);
    }
    
    public List<Telefono> obtenerPorRangoPrecio(Double precioMin, Double precioMax) {
        return telefonoRepository.findByPrecioBetween(precioMin, precioMax);
    }
    
    public List<Telefono> obtenerPorRamMinima(Integer ramGb) {
        return telefonoRepository.findByRamGbGreaterThanEqual(ramGb);
    }
    
    public List<Telefono> obtenerPorAlmacenamientoMinimo(Integer almacenamientoGb) {
        return telefonoRepository.findByAlmacenamientoGbGreaterThanEqual(almacenamientoGb);
    }
    
    public Telefono crear(Telefono telefono) {
        telefono.setFechaCreacion(LocalDateTime.now());
        return telefonoRepository.save(telefono);
    }
    
    public Telefono actualizar(String id, Telefono telefono) {
        return telefonoRepository.findById(id)
            .map(telefonoExistente -> {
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
            .orElseThrow(() -> new RuntimeException("Teléfono no encontrado"));
    }
    
    public void eliminar(String id) {
        telefonoRepository.deleteById(id);
    }
    
    public void desactivar(String id) {
        telefonoRepository.findById(id)
            .map(telefono -> {
                telefono.setActivo(false);
                telefono.setFechaActualizacion(LocalDateTime.now());
                return telefonoRepository.save(telefono);
            })
            .orElseThrow(() -> new RuntimeException("Teléfono no encontrado"));
    }
}
