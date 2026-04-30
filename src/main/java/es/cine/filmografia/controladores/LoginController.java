package es.cine.filmografia.controladores;

// import es.cine.filmografia.modelo.servicios.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    // @Autowired
    // private LoginService loginService;

    // Esta ruta estaba en PeliculaController, la movemos aquí para ser más limpios
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // Busca /WEB-INF/jsp/login.jsp
    }

    // Ruta que procesa el formulario de login.jsp
    @PostMapping("/procesarLogin")
    public String procesarLogin(@RequestParam("login") String login, 
                                @RequestParam("clave") String clave, 
                                Model model, 
                                HttpSession session) {
        
        // --- 1. VALIDACIÓN CONTRA LA BASE DE DATOS ---
        // Descomenta esto cuando tengas tu LoginService listo
        // boolean esValido = loginService.validarAdministrador(login, clave); 
        
        // Simulación temporal: (Borrar cuando uses la BD real)
        boolean esValido = true; 

        // --- 2. SI HAY ERRORES ---
        if (!esValido) {
            // El ejercicio pide informar del error y mostrar botón volver[cite: 1]
            model.addAttribute("errorLogin", "Error: Usuario o contraseña incorrectos.");
            return "login"; // Volvemos a mostrar el formulario
        }

        // --- 3. SI EL LOGIN ES CORRECTO ---
        // Guardamos que el admin está logueado en la sesión
        session.setAttribute("adminLogueado", login);
        
        // El ejercicio pide mostrar una página con los datos introducidos[cite: 1]
        model.addAttribute("usuario", login);
        
        return "panel"; // Busca /WEB-INF/jsp/panel.jsp
    }

    // Ruta para cerrar sesión (siempre es buena práctica tenerla)
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Borramos la sesión
        return "redirect:/"; // Devolvemos al inicio público
    }

    // --- NUEVA RUTA: Registro de nuevo administrador ---
    @GetMapping("/registroAdmin")
    public String mostrarRegistro() {
        return "registro_admin"; // Busca /WEB-INF/jsp/registro_admin.jsp
    }

    // RUTA POST: Para procesar el formulario de registro de administrador
    @PostMapping("/guardarAdmin")
    public String guardarAdmin(@RequestParam("login") String login, 
                               @RequestParam("clave") String clave,
                               Model model) {
        
        // Aquí llamarás a tu servicio para guardar en BD (ej: loginService.guardar(nuevoAdmin))
        
        // El ejercicio no especifica dónde ir tras registrar, lo enviamos al login para que entre
        model.addAttribute("mensajeExito", "Administrador registrado correctamente. Ya puedes iniciar sesión.");
        
        return "login"; 
    }
}