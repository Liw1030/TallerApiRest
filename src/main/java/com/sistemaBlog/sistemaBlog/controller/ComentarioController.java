package com.sistemaBlog.sistemaBlog.controller;

import com.sistemaBlog.sistemaBlog.model.Comentario;
import com.sistemaBlog.sistemaBlog.service.ComentarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {
    private ComentarioService comentarioService;

    @Autowired
    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }

    @GetMapping //*Traer todos
    public List<Comentario> listaCometarios() {
        return comentarioService.obtenerTodos();
    }

    @GetMapping("/id/{id}")
    public Optional<Comentario> obtenerPorId(@PathVariable Long id) {
        return comentarioService.obtenerPorId(id);
    }

    @PostMapping("/Crear")
    public ResponseEntity<String> guardarComentario(@RequestBody Comentario comentario) {
        comentarioService.guardarComentario(comentario);
        return ResponseEntity.ok("Comentario agregado con éxito");
    }

    @DeleteMapping("/Eliminar/{id}")
    public  ResponseEntity<String> eliminarComentario(@PathVariable Long id){
        comentarioService.eliminarPorId(id);
        return  ResponseEntity.ok("Comentario eliminado con éxito");
    }

    @PutMapping("/Editar/{id}")
    public ResponseEntity<String> editarComentario(@PathVariable Long id, @RequestBody Comentario comentarioActualizado){
        comentarioService.editarPorId(id, comentarioActualizado);
        return ResponseEntity.ok("Comentario editado con éxito");
    }
}
