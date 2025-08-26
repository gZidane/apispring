package com.gabriel.spring3;

import jakarta.persistence.*;

@Entity
@Table(name = "ventas")
public class Venta2
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Crear llava foranea de (tabla ventas) id_cliente ---> id (tabla clientes)
    @ManyToOne
    @JoinColumn(name = "id_cliente", referencedColumnName = "id", nullable = false)
    private Cliente datos_cliente;

    // Crear llava foranea de (tabla ventas) id_producto ---> id (tabla productos)
    @ManyToOne
    @JoinColumn(name = "id_producto", referencedColumnName = "id", nullable = false)
    private Producto datos_producto;

    // Campo cantidad
    private Integer cantidad;

    // Campo total
    private float total;

    // Campo fecha
    private String fecha;

    // Crear constructores


    public Venta2() {
    }

    public Venta2(Integer id, Cliente datos_cliente, Producto datos_producto, Integer cantidad, float total, String fecha) {
        this.id = id;
        this.datos_cliente = datos_cliente;
        this.datos_producto = datos_producto;
        this.cantidad = cantidad;
        this.total = total;
        this.fecha = fecha;
    }

    // Crear getters y setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Cliente getDatos_cliente() {
        return datos_cliente;
    }

    public void setDatos_cliente(Cliente datos_cliente) {
        this.datos_cliente = datos_cliente;
    }

    public Producto getDatos_producto() {
        return datos_producto;
    }

    public void setDatos_producto(Producto datos_producto) {
        this.datos_producto = datos_producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
