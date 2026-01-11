package myeshop.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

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
