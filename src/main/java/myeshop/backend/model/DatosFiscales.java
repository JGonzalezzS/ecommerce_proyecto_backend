package myeshop.backend.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Clase que gestiona información sensible/fiscal o estados del proceso.
 * * @author Alejandro Navarro Ortiz
 */

@Entity
@Table(name = "datos_fiscales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosFiscales {

    @Id
    @Column(name = "nif_cif")
    private String nifCif;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId // INDICA QUE LA PK DE ESTA TABLA ES LA MISMA QUE LA FK DE CLIENTE
    @JoinColumn(name = "nif_cif")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Cliente cliente;

    @Column(name = "direccion_fiscal", nullable = false)
    private String direccionFiscal;

    @Column(name = "telefono")
    private String telefono;
}