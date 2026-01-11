package myeshop.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRespuestaDTO {
    private String nif;
    private String nombre;
    private String email;
    // En el listado general a veces no interesa mostrar la dirección, solo info básica
}
