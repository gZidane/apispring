package com.gabriel.spring3;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "post")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Una publicación le corresponde a un solo usuario
    @OneToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id", nullable = false)
    private  Usuario usuario;

    private String texto;

    private String fecha;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImagenPost> imagenes = new ArrayList<>();

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MeGusta> me_gusta;

    public Post() {
    }




    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario.getNombre();
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public List<ImagenPost> getImagenes() {
        return imagenes;
    }

    public void setImagenes(List<ImagenPost> imagenes) {
        this.imagenes = imagenes;
    }

    public Integer getMe_gusta() {
        return me_gusta.size();
    }

    public void setMe_gusta(List<MeGusta> me_gusta) {
        this.me_gusta = me_gusta;
    }
}
