package com.dwes.AccesoManipulacionDatos.repository;

import com.dwes.AccesoManipulacionDatos.model.EmpleadoSeccion;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoSeccionRepository extends CrudRepository<EmpleadoSeccion, Long> {
  List<EmpleadoSeccion> findBySeccionId(Long idSeccion);
  Optional<EmpleadoSeccion> findBySeccionIdAndEmpleadoId(Long IdSeccion, Long IdEmpleado);
  void deleteBySeccionIdAndEmpleadoId(Long seccionId, Long empleadoId);
}

