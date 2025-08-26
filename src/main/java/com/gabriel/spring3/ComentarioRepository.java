package com.gabriel.spring3;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Integer> {

    // Crear método personalizado que obtenga los comentarios por id del post
    List<Comentario> findByPostId(int id);

    Integer countByPostId(int id);
}
