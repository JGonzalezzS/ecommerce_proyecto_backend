package myeshop.backend.repository;

import myeshop.backend.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Integer> {

    // Buscar por nombre (o parte del nombre)
    List<Articulo> findByNombreContainingIgnoreCase(String texto);

    // Buscar productos por debajo de cierto precio
    List<Articulo> findByPrecioActualLessThan(BigDecimal precioMaximo);
}
