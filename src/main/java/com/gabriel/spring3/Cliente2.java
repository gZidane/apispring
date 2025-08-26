package com.gabriel.spring3;


import jakarta.persistence.*;

@Entity
@Table(name = "clientes")
public class Cliente2 {


    // Indicar el campo id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Campo nombre
    private String nombre;

    // Campo rfc
    private String rfc;

    // Campo direccion
    private String direccion;

    // Crear constructores

    public Cliente2() {
    }

    public Cliente2(Integer id, String nombre, String rfc, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.rfc = rfc;
        this.direccion = direccion;
    }

    // Crear getters y setters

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

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
