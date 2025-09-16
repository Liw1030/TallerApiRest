package com.sistemaBlog.sistemaBlog.service;

import com.sistemaBlog.sistemaBlog.model.Comentario;

import java.util.List;
import java.util.Optional;

public interface IcomentarioService {
    List<Comentario> obtenerTodos();
    Optional<Comentario> obtenerPorId(Long id_comentario);
    void guardarComentario(Comentario comentario);
    void eliminarPorId(Long id_comentario);
    void editarPorId(Long id_comentario, Comentario comentarioActualizado);
}
