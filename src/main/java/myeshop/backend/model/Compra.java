package myeshop.backend.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un pedido realizado por un cliente.
 * Gestiona el estado del envío y la fecha de creación.
 * * @author Juan Ramón González Sobero
 */

@Entity
@Table(name = "compras")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @CreationTimestamp
    @Column(name = "fecha_compra", updatable = false)
    private LocalDateTime fechaCompra;

    @Enumerated(EnumType.STRING) // Guarda el nombre "PENDIENTE" en lugar del número 0
    @Column(length = 20)
    private EstadoCompra estado = EstadoCompra.PENDIENTE;

    @Column(name = "direccion_envio", nullable = false)
    private String direccionEnvio;

    // RELACIÓN N:1 con Cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_nif", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Cliente cliente;

    // RELACIÓN 1:N con ArticuloCompra (Detalle de líneas)
    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<ArticuloCompra> articulos = new ArrayList<>();

    // Helper para añadir líneas fácilmente y mantener la coherencia
    public void addArticulo(ArticuloCompra item) {
        articulos.add(item);
        item.setCompra(this);
    }
}
