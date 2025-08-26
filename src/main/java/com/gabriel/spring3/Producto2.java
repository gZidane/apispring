package com.gabriel.spring3;


import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto2
{
    // Campo id que es llave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Campo nombre varchar
    private String nombre;

    // Campo marca varchar
    private String marca;

    // Campo precio float
    private Double precio;

    // Campo stock int
    private Integer stock;

    // Crear constructores
    public Producto2()
    {}

    public Producto2(Integer id, String nombre, String marca, Double precio, Integer stock) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.stock = stock;
    }

    // Crear getter y setters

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

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
