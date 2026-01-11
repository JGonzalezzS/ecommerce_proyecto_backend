package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
