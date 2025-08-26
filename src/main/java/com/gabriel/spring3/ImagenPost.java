package com.gabriel.spring3;

import jakarta.persistence.*;

@Entity
@Table(name = "imagenes_post")
public class ImagenPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_post", referencedColumnName = "id", nullable = false)
    private Post post;

    private String url;

    public ImagenPost() {
    }

    public ImagenPost(Integer id, Post post, String url) {
        this.id = id;
        this.post = post;
        this.url = url;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPost() {
        return post.getId();
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
