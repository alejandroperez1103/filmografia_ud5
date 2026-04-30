package es.cine.filmografia.modelo.servicios;

import es.cine.filmografia.modelo.entidades.Pelicula;
import es.cine.filmografia.modelo.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    // LE CAMBIAMOS EL NOMBRE AQUÍ PARA QUE COINCIDA CON EL CONTROLADOR
    public List<Pelicula> buscarPorDirector(String director) {
        // Usar IgnoreCase es una mejora excelente para que no importe si el usuario escribe en mayúsculas o minúsculas.
        return peliculaRepository.findByDirectorIgnoreCase(director);
    }

    public List<Pelicula> obtenerTodas() {
        return peliculaRepository.findAll();
    }

    public void guardarPelicula(Pelicula pelicula) {
        peliculaRepository.save(pelicula);
    }

    public void eliminarPelicula(Long id) {
        peliculaRepository.deleteById(id);
    }
    
    public Pelicula obtenerPorId(Long id) {
        return peliculaRepository.findById(id).orElse(null);
    }
}