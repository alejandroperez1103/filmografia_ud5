package es.cine.filmografia.modelo.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "administradores")
public class Administrador { // <-- REVISA QUE NO TENGA UNA 'S' AL FINAL AQUÍ

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    // Constructor vacío obligatorio para JPA
    public Administrador() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}