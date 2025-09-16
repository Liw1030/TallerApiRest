package com.sistemaBlog.sistemaBlog.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_autor;

    @Column(nullable = false)
    @NotNull(message = "El campo no debe estar vacío.")
    private String nombre;

    @Column(nullable = false)
    @NotNull(message = "El campo no debe estar vacío.")
    @Email
    private String correo;

    //* Relaciones
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Posteo> posts = new ArrayList<>();

    //* Constructores
    public Autor() {
    }

    public Autor(Long id_autor, String nombre, String correo) {
        this.id_autor = id_autor;
        this.nombre = nombre;
        this.correo = correo;
    }

    //* Getter and setters

    public String getName() {
        return nombre;
    }

    public void setName(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return correo;
    }

    public void setEmail(String correo) {
        this.correo = correo;
    }

    public Long getId() {
        return id_autor;
    }

    public void setId(Long id_autor) {
        this.id_autor = Autor.this.id_autor;
    }
}
