package myeshop.backend.repository;

import myeshop.backend.model.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Capa de repositorio encargada de la persistencia de las Compras y sus detalles.
 * Implementa consultas optimizadas para evitar el problema de N+1, recuperando
 * cabeceras y líneas de pedido en una única transacción hacia la base de datos.
 * * @author Juan Ramón González Sobero
 */

@Repository
public interface CompraRepository extends JpaRepository<Compra, Integer> {

    // Buscar compras de un cliente específico por su NIF
    List<Compra> findByCliente_NifCif(String nifCif);

    // OPTIMIZACIÓN IMPORTANTE (JOIN FETCH):
    // Al recuperar una compra por ID, traemos DE GOLPE al Cliente y las Líneas (Articulos).
    // Esto evita el problema "N+1" y permite ver el detalle completo sin errores Lazy.
    @Query("SELECT c FROM Compra c " +
           "LEFT JOIN FETCH c.cliente " +
           "LEFT JOIN FETCH c.articulos a " +
           "LEFT JOIN FETCH a.articulo " +
           "WHERE c.id = :id")
    Optional<Compra> findByIdWithDetalles(@Param("id") Integer id);
}
