package com.dwes.AccesoManipulacionDatos.repository;

import com.dwes.AccesoManipulacionDatos.model.Empleado;
import com.dwes.AccesoManipulacionDatos.model.EmpleadoSeccion;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoSeccionRepository extends CrudRepository<EmpleadoSeccion, Long> {
  List<EmpleadoSeccion> findBySeccionId(Long idSeccion);
}
