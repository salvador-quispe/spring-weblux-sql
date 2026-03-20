package apt.salvadorquispe.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "telefonos")
public class Telefono {
    
    @Id
    private String id;
    
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotBlank(message = "La marca es obligatoria")
    private String marca;
    
    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;
    
    @Positive(message = "El almacenamiento debe ser mayor a 0")
    private Integer almacenamientoGb;
    
    @Positive(message = "La RAM debe ser mayor a 0")
    private Integer ramGb;
    
    private String color;
    
    @Positive(message = "El precio debe ser mayor a 0")
    private Double precio;
    
    @Positive(message = "El stock debe ser mayor a 0")
    private Integer stock;
    
    private Double pantallaPulgadas;
    
    private Integer camaraMp;
    
    private Integer bateriaMah;
    
    private String sistemaOperativo;
    
    private Boolean es5g = false;
    
    private Boolean activo = true;
    
    private LocalDateTime fechaLanzamiento;
    
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    
    private LocalDateTime fechaActualizacion;
}
