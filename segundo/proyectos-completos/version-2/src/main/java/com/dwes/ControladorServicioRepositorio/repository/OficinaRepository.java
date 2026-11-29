package com.dwes.ControladorServicioRepositorio.repository;

import com.dwes.ControladorServicioRepositorio.model.Empleado;
import com.dwes.ControladorServicioRepositorio.model.Oficina;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OficinaRepository extends JpaRepository<Oficina, Long> {
    List<Oficina> findById(int id);
    List<Oficina> findAllByOficina();
}
