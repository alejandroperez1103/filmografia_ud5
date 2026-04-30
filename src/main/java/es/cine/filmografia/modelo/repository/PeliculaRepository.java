package es.cine.filmografia.modelo.repository;

import es.cine.filmografia.modelo.entidades.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
    
    // Al añadir esta línea, Spring Boot creará la consulta SQL automáticamente.
    List<Pelicula> findByDirectorIgnoreCase(String director);
    
}