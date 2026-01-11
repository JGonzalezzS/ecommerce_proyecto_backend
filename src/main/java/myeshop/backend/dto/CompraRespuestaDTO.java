package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompraRespuestaDTO {
    private Integer id;
    private LocalDateTime fecha;
    private String estado;
    private String direccionEnvio;
    private BigDecimal totalCompra; // Calculado
    private List<LineaCompraDTO> articulos;
}