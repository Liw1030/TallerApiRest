package com.sistemaBlog.sistemaBlog.service;

import com.sistemaBlog.sistemaBlog.model.Autor;

import java.util.List;
import java.util.Optional;

public interface IautorService {
    List<Autor> obtenerTodos();
    Optional<Autor> obtenerPorId(Long id_autor);
    void guardarAutor(Autor autor);
    void eliminarPorId(Long id_autor);
    void editarPorId(Long id_autor, Autor autorActualizado);
}
