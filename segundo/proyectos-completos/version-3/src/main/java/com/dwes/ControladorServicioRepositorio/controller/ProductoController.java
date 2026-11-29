package com.dwes.ControladorServicioRepositorio.controller;

import com.dwes.ControladorServicioRepositorio.dto.ProductoRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Producto;
import com.dwes.ControladorServicioRepositorio.service.ProductoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductoController {
    private final ProductoService productoService;


    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/producto")
    public List<ProductoRequestDTO> searchProducto(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) Double precio) {
        return productoService.searchProducto(nombre, categoria, precio);
    }

}
