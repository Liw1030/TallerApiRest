package com.sistemaBlog.sistemaBlog.service;

import com.sistemaBlog.sistemaBlog.model.Comentario;
import com.sistemaBlog.sistemaBlog.model.Posteo;
import com.sistemaBlog.sistemaBlog.repository.IcomentariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import javax.swing.plaf.PanelUI;
import java.util.List;
import java.util.Optional;

@Service
public class ComentarioService implements  IcomentarioService{
    public IcomentariosRepository icomentariosRepository;

    @Autowired
    public ComentarioService(IcomentariosRepository icomentariosRepository){
        this.icomentariosRepository = icomentariosRepository;
    }

    @Override
    public List<Comentario> obtenerTodos() {
        return icomentariosRepository.findAll();
    }

    @Override
    public Optional<Comentario> obtenerPorId( Long id_comentario) {
        return icomentariosRepository.findById(id_comentario);
    }

    @Override
    public void guardarComentario( Comentario comentario) {
        icomentariosRepository.save(comentario);
    }

    @Override
    public void eliminarPorId( Long id_comentario) {
        icomentariosRepository.deleteById(id_comentario);
    }

    @Override
    public void editarPorId( Long id_comentario, Comentario comentarioActualizado) {
        Optional<Comentario> existe = icomentariosRepository.findById(id_comentario);
        if (existe.isPresent()){
            Comentario comentNuevo = existe.get();
            comentNuevo.setTexto(comentarioActualizado.getTexto());
            comentNuevo.setFechaCreacion(comentarioActualizado.getFechaCreacion());
            icomentariosRepository.save(comentNuevo);
        } else {
            throw new RuntimeException("No se encontro el post con el id: "+ id_comentario);
        }
    }
}
