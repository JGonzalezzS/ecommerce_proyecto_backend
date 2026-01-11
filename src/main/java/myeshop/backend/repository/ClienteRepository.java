package myeshop.backend.repository;

import myeshop.backend.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, String> {

    // Método derivado: buscar por email
    Optional<Cliente> findByEmail(String email);

    // OPTIMIZACIÓN: Al buscar por ID, traer también los Datos Fiscales en la misma consulta
    // para evitar hacer 2 selects si accedemos a ellos.
    @Query("SELECT c FROM Cliente c LEFT JOIN FETCH c.datosFiscales WHERE c.nifCif = :nif")
    Optional<Cliente> findByIdWithDatosFiscales(@Param("nif") String nif);
}
