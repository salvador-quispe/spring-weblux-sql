package apt.salvadorquispe.repository;

import apt.salvadorquispe.model.Telefono;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface TelefonoRepository extends ReactiveCrudRepository<Telefono, Long> {
    
    Flux<Telefono> findByActivo(Boolean activo);
    
    Flux<Telefono> findByMarca(String marca);
    
    @Query("SELECT * FROM telefonos WHERE LOWER(nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Flux<Telefono> findByNombreContainingIgnoreCase(String nombre);
    
    Flux<Telefono> findBySistemaOperativo(String sistemaOperativo);
    
    Flux<Telefono> findByEs5g(Boolean es5g);
    
    @Query("SELECT * FROM telefonos WHERE precio BETWEEN :precioMin AND :precioMax")
    Flux<Telefono> findByPrecioBetween(Double precioMin, Double precioMax);
    
    @Query("SELECT * FROM telefonos WHERE ram_gb >= :ramGb")
    Flux<Telefono> findByRamGbGreaterThanEqual(Integer ramGb);
    
    @Query("SELECT * FROM telefonos WHERE almacenamiento_gb >= :almacenamientoGb")
    Flux<Telefono> findByAlmacenamientoGbGreaterThanEqual(Integer almacenamientoGb);
}
