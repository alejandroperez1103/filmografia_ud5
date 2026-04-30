package es.cine.filmografia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan; // Añade esta importación

@SpringBootApplication
@ComponentScan(basePackages = "es.cine.filmografia") // <--- FUERZA EL ESCANEO AQUÍ
public class FilmografiaApplication {
    public static void main(String[] args) {
        SpringApplication.run(FilmografiaApplication.class, args);
    }
}