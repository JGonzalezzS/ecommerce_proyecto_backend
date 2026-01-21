package myeshop.backend.repository;

import myeshop.backend.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Capa de repositorio encargada de la persistencia de datos para los Artículos.
 * Proporciona métodos para realizar búsquedas avanzadas en el catálogo, como
 * filtros por nombre o por rango de precio actual en la base de datos Oracle.
 * * @author Juan Ramón González Sobero
 */

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Integer> {

    // Buscar por nombre (o parte del nombre)
    List<Articulo> findByNombreContainingIgnoreCase(String texto);

    // Buscar productos por debajo de cierto precio
    List<Articulo> findByPrecioActualLessThan(BigDecimal precioMaximo);
}
