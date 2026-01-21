package myeshop.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Entidad que representa la línea de detalle de una compra (tabla intermedia).
 * Almacena la relación entre artículos y pedidos con precio congelado.
 * * @author Juan Ramón González Sobero
 */

@Entity
@Table(name = "articulo_compra")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticuloCompra {

    @EmbeddedId
    private ArticuloCompraId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("compraId") // Vincula con el campo 'compraId' de la clave compuesta
    @JoinColumn(name = "compra_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Compra compra;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("articuloId") // Vincula con el campo 'articuloId' de la clave compuesta
    @JoinColumn(name = "articulo_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Articulo articulo;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(name = "precio_unitario_congelado", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitarioCongelado;

    // Constructor útil para crear líneas rápidamente
    public ArticuloCompra(Compra compra, Articulo articulo, Integer cantidad) {
        this.compra = compra;
        this.articulo = articulo;
        this.cantidad = cantidad;
        this.precioUnitarioCongelado = articulo.getPrecioActual();
        this.id = new ArticuloCompraId(compra.getId(), articulo.getId());
    }
}