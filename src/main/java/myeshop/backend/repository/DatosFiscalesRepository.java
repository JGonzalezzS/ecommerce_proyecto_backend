package myeshop.backend.repository;

import myeshop.backend.model.DatosFiscales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Capa de repositorio encargada de la persistencia de los Datos Fiscales.
 * Aunque normalmente se accede a través de la entidad Cliente, este repositorio
 * permite operaciones directas sobre la información fiscal y de contacto.
 * * @author Alejandro Navarro Ortiz
 */

@Repository
public interface DatosFiscalesRepository extends JpaRepository<DatosFiscales, String> {
    // Normalmente accederemos a través del Cliente, pero dejamos esto por si acaso
}