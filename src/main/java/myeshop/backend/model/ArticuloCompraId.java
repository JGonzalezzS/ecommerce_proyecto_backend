package myeshop.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

/**
 * Clase que representa la clave primaria compuesta para la entidad ArticuloCompra.
 * Vincula de forma única una compra con un artículo específico en la base de datos Oracle.
 * * @author Alejandro Navarro Ortiz
 * @version 1.0
 */

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticuloCompraId implements Serializable {

    @Column(name = "compra_id")
    private Integer compraId;

    @Column(name = "articulo_id")
    private Integer articuloId;
}
