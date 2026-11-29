package com.ibqdwes.MiPrimerProyecto.controllers.mapping;

public class Producto {
    private String nombre;
    private String descripcion;
     private int precio;
     private String categoria;
     private int sKU;
     private String disponibilidad;
     private int fechaDeLanzamiento;

    public int getFechaDeLanzamiento() {
        return fechaDeLanzamiento;
    }

    public void setFechaDeLanzamiento(int fechaDeLanzamiento) {
        this.fechaDeLanzamiento = fechaDeLanzamiento;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public int getsKU() {
        return sKU;
    }

    public void setsKU(int sKU) {
        this.sKU = sKU;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                ", categoria='" + categoria + '\'' +
                ", sKU=" + sKU +
                ", disponibilidad=" + disponibilidad +
                ", fechaDeLanzamiento=" + fechaDeLanzamiento +
                '}';
    }
}
