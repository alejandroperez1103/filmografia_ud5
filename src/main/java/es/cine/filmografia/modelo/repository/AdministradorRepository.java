package es.cine.filmografia.modelo.repository;

import es.cine.filmografia.modelo.entidades.Administrador; // <-- ESTA LÍNEA ES CLAVE
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdministradorRepository extends JpaRepository<Administrador, Long> {
    Optional<Administrador> findByUsername(String username);
}