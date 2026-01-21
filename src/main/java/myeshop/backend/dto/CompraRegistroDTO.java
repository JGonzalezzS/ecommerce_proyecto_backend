package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Objeto de transferencia de datos (DTO) para representar la información de Compra.
 * Utilizado para desacoplar las entidades de base de datos de la capa de presentación.
 * * @author Juan Ramón González
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompraRegistroDTO {
    private String clienteNif;
    private String direccionEnvio;
    private List<LineaCompraDTO> lineas; // Lista de IDs y cantidades
}
