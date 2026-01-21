package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Objeto de transferencia de datos (DTO) para representar la información de Cliente.
 * Utilizado para desacoplar las entidades de base de datos de la capa de presentación.
 * * @author Alejandro Navarro Ortiz
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRegistroDTO {
    private String nif;
    private String nombreCompleto;
    private String email;
    
    // Datos Fiscales aplanados (para que la vista envíe todo junto)
    private String direccionFiscal;
    private String telefono;
}
