package com.dwes.ControladorServicioRepositorio.repository;

import com.dwes.ControladorServicioRepositorio.model.Disponibilidad;
import com.dwes.ControladorServicioRepositorio.model.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Disponibilidad, Integer> {
    List<Disponibilidad> findByFechaBetweenAndDisponibleTrue(LocalDate fechaincio, LocalDate fechafin);
}
