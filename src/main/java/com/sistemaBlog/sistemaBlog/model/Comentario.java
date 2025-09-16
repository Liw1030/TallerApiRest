package com.sistemaBlog.sistemaBlog.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_comentarios;

    @Column(nullable = false, columnDefinition = "TEXT")
    @NotNull(message = "El campo no debe estar vacío.")
    private String texto;

    @Column(nullable = false)
    @NotNull(message = "El campo no debe estar vacío.")
    private LocalDate fechaCreacion;

    //* Relaciones
    @ManyToOne
    @JoinColumn(name = "id")
    @JsonBackReference
    private Posteo posteo;


    //* Constructores
    public Comentario() {
    }

    public Comentario(Long id_comentarios, String texto, LocalDate fechaCreacion) {
        this.id_comentarios = id_comentarios;
        this.texto = texto;
        this.fechaCreacion = fechaCreacion;
    }

    //* getter and setter

    public Long getId() {
        return id_comentarios;
    }

    public void setId(Long id_comentarios) {
        this.id_comentarios = id_comentarios;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
