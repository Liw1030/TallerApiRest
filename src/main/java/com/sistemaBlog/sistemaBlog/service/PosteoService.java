package com.sistemaBlog.sistemaBlog.service;

import com.sistemaBlog.sistemaBlog.model.Comentario;
import com.sistemaBlog.sistemaBlog.model.Posteo;
import com.sistemaBlog.sistemaBlog.repository.IposteoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class PosteoService  implements IservicePosteo {
    public IposteoRepository posteoRepository;

    @Autowired
    public PosteoService(IposteoRepository posteoRepository){
        this.posteoRepository = posteoRepository;
    }

    @Override
    public List<Posteo> obtenerTodos() {
        return posteoRepository.findAll();
    }

    @Override
    public Optional<Posteo> obtenerPorId(Long id) {
        return posteoRepository.findById(id);
    }

    @Override
    public void guardarPosteo( Posteo posteo) {
        posteoRepository.save(posteo);
    }

    @Override
    public void eliminarPorId(Long id) {
        posteoRepository.deleteById(id);
    }

    @Override
    public void editarPorId( Long id,   Posteo posteoActualizado) {
        Optional<Posteo> existe = posteoRepository.findById(id);
        if(existe.isPresent()){
            Posteo posteoNuevo = existe.get();
            posteoNuevo.setTitulo(posteoActualizado.getTitulo());
            posteoRepository.save(posteoNuevo);
        }else {
            throw new RuntimeException("No se encontro el post con el id: "+ id);
        }
    }

    @Override
    @Transactional
    public void guardarPostConComentario(Posteo posteo, Comentario comentario) {
    }


}
