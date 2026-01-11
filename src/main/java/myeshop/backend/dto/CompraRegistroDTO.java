package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompraRegistroDTO {
    private String clienteNif;
    private String direccionEnvio;
    private List<LineaCompraDTO> lineas; // Lista de IDs y cantidades
}
