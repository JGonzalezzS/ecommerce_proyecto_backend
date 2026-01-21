package myeshop.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Entidad que representa un producto en el catálogo de la base de datos Oracle.
 * * @author Alejandro Navarro Ortiz
 */

@Entity
@Table(name = "articulos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Compatible con Oracle 12c+ IDENTITY
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Lob // Para CLOB en Oracle (Textos largos)
    @Column(nullable = true)
    private String descripcion;

    @Column(name = "precio_actual", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioActual;

    @Column(nullable = false)
    private Integer stock = 0;
}