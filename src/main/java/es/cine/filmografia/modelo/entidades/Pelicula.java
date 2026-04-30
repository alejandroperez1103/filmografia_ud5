package es.cine.filmografia.modelo.entidades;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "pelicula")
public class Pelicula {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 128, nullable = false)
    private String director;

    @Column(length = 128, nullable = false)
    private String titulo;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    // --- Constructor vacío obligatorio para Spring JPA ---
    public Pelicula() {
    }

    // --- Constructores adicionales (Opcional pero útil) ---
    public Pelicula(String director, String titulo, Date fecha) {
        this.director = director;
        this.titulo = titulo;
        this.fecha = fecha;
    }

    // --- Getters y Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}