package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticuloDTO {
    private Integer id; // Null al crear
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
}
