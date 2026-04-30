package es.cine.filmografia.controladores;

import es.cine.filmografia.modelo.servicios.PeliculaService;
import es.cine.filmografia.modelo.entidades.Pelicula;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/info")
    public String mostrarInfo() {
        return "info"; 
    }

    @GetMapping("/consulta")
    public String mostrarConsulta() {
        return "consulta"; 
    }

    @PostMapping("/consultar")
    public String procesarConsulta(@RequestParam("director") String director, Model model, HttpSession session) {
        List<Pelicula> peliculas = peliculaService.buscarPorDirector(director);
        if (peliculas == null || peliculas.isEmpty()) {
            model.addAttribute("error", "No se han encontrado películas para el director: " + director);
            return "consulta"; 
        }
        List<String> directoresConsultados = (List<String>) session.getAttribute("directoresConsultados");
        if (directoresConsultados == null) {
            directoresConsultados = new ArrayList<>();
        }
        if (!directoresConsultados.contains(director)) {
            directoresConsultados.add(director);
        }
        session.setAttribute("directoresConsultados", directoresConsultados);
        model.addAttribute("peliculas", peliculas);
        model.addAttribute("director", director);
        return "resultados"; 
    }

    @GetMapping("/resumen")
    public String mostrarResumen() {
        return "resumen"; 
    }

    @GetMapping("/nuevaConsulta")
    public String nuevaConsulta(HttpSession session) {
        session.invalidate(); 
        return "redirect:/consulta"; 
    }

    @GetMapping("/mantenimiento")
    public String mostrarMantenimiento(Model model, HttpSession session) {
        if (session.getAttribute("adminLogueado") == null) return "redirect:/login";
        List<Pelicula> todasLasPeliculas = peliculaService.obtenerTodas();
        model.addAttribute("peliculas", todasLasPeliculas);
        return "mantenimiento"; 
    }

    @GetMapping("/eliminarPelicula")
    public String eliminarPelicula(@RequestParam("id") Long id, HttpSession session) {
        if (session.getAttribute("adminLogueado") == null) return "redirect:/login";
        peliculaService.eliminarPelicula(id);
        return "redirect:/mantenimiento"; 
    }

    // --- NUEVA RUTA: Muestra el formulario vacío para ALTA ---
    @GetMapping("/altaPelicula")
    public String mostrarFormularioAlta(HttpSession session) {
        if (session.getAttribute("adminLogueado") == null) return "redirect:/login";
        return "alta_pelicula"; // Busca alta_pelicula.jsp
    }

    @GetMapping("/modificarPelicula")
    public String mostrarFormularioEditar(@RequestParam("id") Long id, Model model, HttpSession session) {
        if (session.getAttribute("adminLogueado") == null) return "redirect:/login";
        Pelicula pelicula = peliculaService.obtenerPorId(id);
        model.addAttribute("pelicula", pelicula);
        return "editar_pelicula"; 
    }

    @PostMapping("/guardarCambiosPelicula")
    public String guardarCambios(@RequestParam(value="id", required=false) Long id,
                                 @RequestParam("titulo") String titulo,
                                 @RequestParam("director") String director,
                                 @RequestParam("fecha") @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") Date fecha,
                                 HttpSession session) {
        
        // Verificamos sesión antes de nada
        if (session.getAttribute("adminLogueado") == null) return "redirect:/login";
        
        // Si viene ID es una modificación, si no, es un alta nueva
        Pelicula p = (id != null) ? peliculaService.obtenerPorId(id) : new Pelicula();
        
        p.setTitulo(titulo);
        p.setDirector(director);
        p.setFecha(fecha); 
        
        // Guardamos en la base de datos a través del servicio
        peliculaService.guardarPelicula(p);
        
        return "redirect:/mantenimiento"; // Redirigimos al listado actualizado
    }
}