package com.ibqdwes.MiPrimerProyecto.controllers;

import com.ibqdwes.MiPrimerProyecto.controllers.mapping.Producto;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FormularioController {

    @PostMapping("/app/postEj3")
    public String mostrarDatos(@ModelAttribute Producto producto) {

        return "<h1>Información del producto</h1>" +
                "<p>Nombre: " + producto.getNombre() + "</p>" +
                "<p>Descripción: " + producto.getDescripcion()+ "</p>" +
                "<p>Precio: " + producto.getPrecio() + "</p>" +
                "<p>Categoría: " + producto.getCategoria() + "</p>" +
                "<p>SKU: " + producto.getsKU() + "</p>" +
                "<p>Disponibilidad: " + producto.getDisponibilidad() + "</p>" +
                "<p>Fecha de lanzamiento: " + producto.getFechaDeLanzamiento() + "</p>";
    }
}