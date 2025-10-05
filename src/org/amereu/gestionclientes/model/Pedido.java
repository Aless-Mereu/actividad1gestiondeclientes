package org.amereu.gestionclientes.model;

import java.io.Serializable;

public class Pedido implements Serializable {

    private static final long serialVersionUID = 1L;
    private int id;
    private int idCliente;
    private String descripcion;
    private int cantidad;

    public Pedido() {
    }

    public Pedido(int id, int idCliente, String descripcion, int cantidad) {
        this.id = id;
        this.idCliente = idCliente;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }

    public int getId() {
        return id;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setCantidad(double precio) {
        this.cantidad = cantidad;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return String.format("%d,%d,%s,%d",  id, idCliente,descripcion,cantidad);
    }
}
