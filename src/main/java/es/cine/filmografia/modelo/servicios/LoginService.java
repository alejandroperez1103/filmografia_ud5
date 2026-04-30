package es.cine.filmografia.modelo.servicios;

import es.cine.filmografia.modelo.entidades.Administrador;
import es.cine.filmografia.modelo.repository.AdministradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class LoginService {

    @Autowired
    private AdministradorRepository administradorRepository;

    /**
     * Valida si las credenciales introducidas existen en la base de datos.
     * Cumple con el requisito de logeo para administradores.
     */
    public boolean validarUsuario(String username, String password) {
        // Buscamos al administrador por su nombre de usuario (login)
        Optional<Administrador> admin = administradorRepository.findByUsername(username);
        
        // Verificamos si el usuario existe y si la contraseña coincide con la almacenada
        // Nota: En este ejercicio la clave se compara en texto plano según el script SQL
        return admin.isPresent() && admin.get().getPassword().equals(password);
    }
}