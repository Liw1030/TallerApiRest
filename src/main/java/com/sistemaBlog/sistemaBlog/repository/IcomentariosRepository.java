package com.sistemaBlog.sistemaBlog.repository;

import com.sistemaBlog.sistemaBlog.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IcomentariosRepository  extends JpaRepository<Comentario, Long> {
}
