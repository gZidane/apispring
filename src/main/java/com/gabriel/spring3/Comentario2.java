package com.gabriel.spring3;

import jakarta.persistence.*;

@Entity
@Table(name = "comentarios")
public class Comentario2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Campo texto varchar
    private String texto;

    // Campo id_usuario que es llave foranea hacia Usuario
    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id", nullable = false)
    private Usuario usuario;

    // Campo id_post que es llave foranea hacia Post
    @ManyToOne
    @JoinColumn(name = "id_post", referencedColumnName = "id", nullable = false)
    private Post post;

    // Crear constructores

    public Comentario2() {
    }

    public Comentario2(Integer id, String texto, Usuario usuario, Post post) {
        this.id = id;
        this.texto = texto;
        this.usuario = usuario;
        this.post = post;
    }

    // Crear getters y setters


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }
}
