package com.gabriel.spring3;


import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario2
{
    // Crear id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Campo nombre varchar
    private String nombre;

    // Campo correo varchar
    private String correo;

    // Campo password varchar
    private String password;

    // Crear constructores

    public Usuario2() {
    }

    public Usuario2(Integer id, String nombre, String correo, String password) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
    }

    // Generear getters y setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
