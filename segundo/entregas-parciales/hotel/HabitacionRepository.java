package com.dwes.ControladorServicioRepositorio.repository;

import com.dwes.ControladorServicioRepositorio.model.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitacionRepository
        extends JpaRepository<Habitacion, Integer> {

    List<Habitacion> findByTipoAndPrecioLessThanEqual(
            String tipo, double precio
    );
}