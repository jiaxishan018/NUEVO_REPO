package com.example.practica3_crearunalistadelacompra;

public class Item {
    private String nombre;
    private int cantidad;
    private int imagen;

    public Item(String nombre, int cantidad, int imagen) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }
    public int getCantidad() {
        return cantidad;
    }
    public int getImagen() {
        return imagen;
    }
}
