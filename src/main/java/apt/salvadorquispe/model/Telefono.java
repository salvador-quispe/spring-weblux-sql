package apt.salvadorquispe.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("telefonos")
public class Telefono {
    
    @Id
    private Long id;
    
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotBlank(message = "La marca es obligatoria")
    private String marca;
    
    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;
    
    @Column("almacenamiento_gb")
    @Positive(message = "El almacenamiento debe ser mayor a 0")
    private Integer almacenamientoGb;
    
    @Column("ram_gb")
    @Positive(message = "La RAM debe ser mayor a 0")
    private Integer ramGb;
    
    private String color;
    
    @Positive(message = "El precio debe ser mayor a 0")
    private Double precio;
    
    @Positive(message = "El stock debe ser mayor a 0")
    private Integer stock;
    
    @Column("pantalla_pulgadas")
    private Double pantallaPulgadas;
    
    @Column("camara_mp")
    private Integer camaraMp;
    
    @Column("bateria_mah")
    private Integer bateriaMah;
    
    @Column("sistema_operativo")
    private String sistemaOperativo;
    
    @Column("es_5g")
    private Boolean es5g = false;
    
    private Boolean activo = true;
    
    @Column("fecha_lanzamiento")
    private LocalDateTime fechaLanzamiento;
    
    @Column("fecha_creacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    
    @Column("fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
}
