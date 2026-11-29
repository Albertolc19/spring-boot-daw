package com.dwes.ControladorServicioRepositorio.repository;

import com.dwes.ControladorServicioRepositorio.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByNombre(String nombre);
    List<Producto> findByCategoria(String categoria);
    List<Producto> findByPrecioAndCategoria(Double precio, String categoria);
    List<Producto> findByPrecioAndNombre(Double precio, String nombre);
    List<Producto> findByCategoriaAndNombre(String categoria, String nombre);
    List<Producto> findByPrecio(Double precio);
    List<Producto> findByNombreAndCategoriaAndPrecio(String nombre, String categoria, Double precio);
}
