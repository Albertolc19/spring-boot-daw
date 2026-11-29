package com.dwes.ControladorServicioRepositorio.service;

import com.dwes.ControladorServicioRepositorio.dto.EmpleadoRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.ProductoRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Empleado;
import com.dwes.ControladorServicioRepositorio.model.Producto;
import com.dwes.ControladorServicioRepositorio.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    private ProductoRequestDTO mapToRequestDTO(Producto producto) {
        return ProductoRequestDTO.builder().nombre(producto.getNombre()).categoria(producto.getCategoria()).precio(producto.getPrecio()).build();
    }

    public List<ProductoRequestDTO> searchProducto(String nombre, String categoria, Double precio) {

        List<Producto> productos=new ArrayList<>();
        if (nombre != null && categoria != null && precio != null) {
            productos = productoRepository.findByNombreAndCategoriaAndPrecio(nombre, categoria, precio);

        } else if (nombre != null && categoria != null) {
            productos = productoRepository.findByCategoriaAndNombre(nombre, categoria);
        } else if (precio != null && nombre != null) {
            productos = productoRepository.findByPrecioAndNombre(precio, nombre);
        } else if (precio != null && categoria != null) {
            productos = productoRepository.findByPrecioAndCategoria(precio, categoria);
        } else if (nombre != null) {
            productos = productoRepository.findByNombre(nombre);
        } else if (categoria != null) {
            productos = productoRepository.findByCategoria(categoria);
        } else if (precio != null) {
            productos = productoRepository.findByPrecio(precio);
        } else {
            productos = productoRepository.findAll();
        }
        return productos.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

}
