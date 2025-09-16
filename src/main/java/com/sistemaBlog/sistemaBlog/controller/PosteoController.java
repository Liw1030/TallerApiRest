package com.sistemaBlog.sistemaBlog.controller;

import com.sistemaBlog.sistemaBlog.model.Posteo;
import com.sistemaBlog.sistemaBlog.service.PosteoService;
import org.aspectj.lang.annotation.DeclareWarning;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Posteos")
public class PosteoController {
    private PosteoService posteoService;

    @Autowired
    public PosteoController(PosteoService posteoService) {
        this.posteoService = posteoService;
    }

    @GetMapping //*Traer todos
    public List<Posteo> listaPosteos() {
        return posteoService.obtenerTodos();
    }

    @GetMapping("/id/{id}")
    public Optional<Posteo> obtenerPorId(@PathVariable Long id) {
        return posteoService.obtenerPorId(id);
    }

    @PostMapping("/Crear")
    public ResponseEntity<String> guardarPosteo(@RequestBody Posteo posteo) {
        posteoService.guardarPosteo(posteo);
        return ResponseEntity.ok("Posteo agregado con éxito");
    }

    @DeleteMapping("/Eliminar/{id}")
    public  ResponseEntity<String> eliminarPosteo(@PathVariable Long id){
        posteoService.eliminarPorId(id);
        return  ResponseEntity.ok("Posteo eliminado con éxito");
    }

    @PutMapping("/Editar/{id}")
    public ResponseEntity<String> editarPosteo(@PathVariable Long id, @RequestBody Posteo posteoActualizado){
        posteoService.editarPorId(id, posteoActualizado);
        return ResponseEntity.ok("Posteo editado con éxito");
    }

}

