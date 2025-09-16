package com.sistemaBlog.sistemaBlog.service;

import com.sistemaBlog.sistemaBlog.model.Comentario;
import com.sistemaBlog.sistemaBlog.model.Posteo;

import java.util.List;
import java.util.Optional;

public interface IservicePosteo {
    List<Posteo> obtenerTodos();
    Optional<Posteo> obtenerPorId(Long id);
    void guardarPosteo(Posteo posteo);
    void eliminarPorId(Long id);
    void editarPorId(Long id, Posteo posteoActualizado);
    void guardarPostConComentario(Posteo posteo, Comentario comentario);
}
