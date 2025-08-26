package com.gabriel.spring3;


import jakarta.persistence.*;

@Entity
@Table(name = "post")
public class Post2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Campo texto varchar
    private String texto;

    // Campo fecha varchar
    private String fecha;

    // Campo id_usuario llave foranea hacia modelo Usuario
    @OneToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id", nullable = false)
    private Usuario usuario;


}
