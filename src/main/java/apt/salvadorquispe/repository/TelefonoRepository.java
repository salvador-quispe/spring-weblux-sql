package apt.salvadorquispe.repository;

import apt.salvadorquispe.model.Telefono;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TelefonoRepository extends MongoRepository<Telefono, String> {
    
    List<Telefono> findByActivo(Boolean activo);
    
    List<Telefono> findByMarca(String marca);
    
    List<Telefono> findByNombreContainingIgnoreCase(String nombre);
    
    List<Telefono> findBySistemaOperativo(String sistemaOperativo);
    
    List<Telefono> findByEs5g(Boolean es5g);
    
    List<Telefono> findByPrecioBetween(Double precioMin, Double precioMax);
    
    List<Telefono> findByRamGbGreaterThanEqual(Integer ramGb);
    
    List<Telefono> findByAlmacenamientoGbGreaterThanEqual(Integer almacenamientoGb);
}
