package myeshop.backend.repository;

import myeshop.backend.model.DatosFiscales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DatosFiscalesRepository extends JpaRepository<DatosFiscales, String> {
    // Normalmente accederemos a través del Cliente, pero dejamos esto por si acaso
}