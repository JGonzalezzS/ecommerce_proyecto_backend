package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LineaCompraDTO {
    private Integer articuloId;
    private String nombreArticulo; // Solo para respuesta
    private Integer cantidad;
    private BigDecimal precioUnitario; // Solo para respuesta
}
