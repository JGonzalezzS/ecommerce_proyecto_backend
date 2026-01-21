package myeshop.backend.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa a un cliente registrado en el sistema.
 * Incluye relaciones con sus datos fiscales y su histórico de compras.
 * * @author Alejandro Navarro Ortiz
 */

@Entity
@Table(name = "clientes")
@Data // Genera Getters, Setters, ToString, Equals, HashCode
@NoArgsConstructor // Constructor vacío obligatorio para JPA
@AllArgsConstructor
public class Cliente {

    @Id
    @Column(name = "nif_cif", length = 20)
    private String nifCif; // PK manual (String)

    @Column(name = "nombre_completo", nullable = false, length = 150)
    private String nombreCompleto;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @CreationTimestamp // Spring gestiona la fecha automáticamente al guardar
    @Column(name = "fecha_registro", updatable = false)
    private LocalDateTime fechaRegistro;

    // RELACIÓN 1:1 (Dueño de la relación inversa)
    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude // IMPORTANTE: Evita bucle infinito en impresiones de consola
    @EqualsAndHashCode.Exclude
    private DatosFiscales datosFiscales;

    // RELACIÓN 1:N (Con Compras)
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Compra> compras = new ArrayList<>();
}