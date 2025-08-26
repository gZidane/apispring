package com.gabriel.spring3;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Integer> {

    // Crear métodos personalizados
    // Los métodos personalizados, sirven para FILTRAR datos mediante otros campos
    // y no solo por el id
    List<Post> findByUsuarioId(int id); // Select * from post where id_usuario = 1

}
