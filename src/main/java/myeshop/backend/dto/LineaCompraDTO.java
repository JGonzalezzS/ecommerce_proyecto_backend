package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * Objeto de transferencia de datos (DTO) para representar la información de una línea de compra.
 * Utilizado para desacoplar las entidades de base de datos de la capa de presentación.
 * * @author Juan Ramón González
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LineaCompraDTO {
    private Integer articuloId;
    private String nombreArticulo; // Solo para respuesta
    private Integer cantidad;
    private BigDecimal precioUnitario; // Solo para respuesta
}
