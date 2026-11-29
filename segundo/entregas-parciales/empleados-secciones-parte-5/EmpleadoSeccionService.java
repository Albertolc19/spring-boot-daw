package com.dwes.AccesoManipulacionDatos.service;

import com.dwes.AccesoManipulacionDatos.dto.EmpladoRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Empleado;
import com.dwes.AccesoManipulacionDatos.model.EmpleadoSeccion;
import com.dwes.AccesoManipulacionDatos.model.Seccion;
import com.dwes.AccesoManipulacionDatos.repository.EmpleadoRepository;
import com.dwes.AccesoManipulacionDatos.repository.EmpleadoSeccionRepository;
import com.dwes.AccesoManipulacionDatos.repository.SeccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmpleadoSeccionService {
    private final EmpleadoRepository empleadoRepository;
    private final SeccionRepository seccionRepository;
    private final EmpleadoSeccionRepository empleadoSeccionRepository;

    public EmpleadoSeccionService(EmpleadoRepository empleadoRepository, SeccionRepository seccionRepository, EmpleadoSeccionRepository empleadoSeccionRepository) {
        this.empleadoRepository = empleadoRepository;
        this.seccionRepository = seccionRepository;
        this.empleadoSeccionRepository = empleadoSeccionRepository;
    }

    private EmpladoRequestDTO mapToRequestDTO(Empleado empleado) {
        return EmpladoRequestDTO.builder().nombre(empleado.getNombre()).apellido(empleado.getApellido()).correoElectronico(empleado.getCorreo_electronico()).build();
    }

    @Transactional
    public void asignarEmpleadoASeccion(Long empleadoId, Long seccionId) {
        Optional<Empleado> optionalEmpleado = empleadoRepository.findById(empleadoId);
        Optional<Seccion> optionalSeccion = seccionRepository.findById(seccionId);

        if (optionalEmpleado.isPresent() && optionalSeccion.isPresent()) {
            Empleado empleado = optionalEmpleado.get();
            Seccion seccion = optionalSeccion.get();

            // Crear una nueva instancia de EmpleadoSeccion
            EmpleadoSeccion empleadoSeccion = new EmpleadoSeccion();
            empleadoSeccion.setEmpleado(empleado);
            empleadoSeccion.setSeccion(seccion);
            empleadoSeccion.setId_empleado(empleado.getId());
            empleadoSeccion.setId_seccion(seccion.getId());

            empleadoSeccionRepository.save(empleadoSeccion);

        } else {
            // Manejar el caso en que no se encuentre el empleado o la sección
            throw new IllegalArgumentException("Empleado o sección no encontrados");
        }
    }

    @Transactional(readOnly = true)
    public List<EmpladoRequestDTO> getEmpleadoSeccion(Long idSeccion){
        List<EmpleadoSeccion> empleadoSecciones = empleadoSeccionRepository.findBySeccionId(idSeccion);
        List<Empleado> empleados=new ArrayList<>();
        for(EmpleadoSeccion empleadoSeccion : empleadoSecciones){
            empleados.add(empleadoSeccion.getEmpleado());
        }
        return empleados.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }
    public String cambiarSeccion(Long idEmpleado, Long idSeccionAntigua, Long idSeccionNueva){

        String resultado="Se ha actualizado la seccion del empleado";
        Empleado empleado=new Empleado();
        Seccion seccionNueva=new Seccion();
        Optional<Empleado> empleadoOptional = empleadoRepository.findById(idEmpleado);

        if (empleadoOptional.isPresent()) {
            empleado = empleadoOptional.get();
        } else {
            resultado = "Empleado no encontrado";
        }

        Optional<Seccion> optionalSeccion = seccionRepository.findById(idSeccionNueva);

        if (optionalSeccion.isPresent()){
            seccionNueva = optionalSeccion.get();
        } else {
            resultado = "Seccion no encontrada";
        }

        Optional<EmpleadoSeccion> optionalEmpleadoSeccion= empleadoSeccionRepository.findBySeccionIdAndEmpleadoId(idSeccionAntigua,idEmpleado);
        EmpleadoSeccion empleadoSeccionExistente = optionalEmpleadoSeccion.get();
        empleadoSeccionRepository.delete(empleadoSeccionExistente);
        EmpleadoSeccion nuevoEmpleadoSeccion = new EmpleadoSeccion();
        nuevoEmpleadoSeccion.setEmpleado(empleado);
        nuevoEmpleadoSeccion.setSeccion(seccionNueva);
        nuevoEmpleadoSeccion.setId_empleado(empleado.getId());
        nuevoEmpleadoSeccion.setId_seccion(seccionNueva.getId());
        empleadoSeccionRepository.save(nuevoEmpleadoSeccion);
        return resultado;
    }

    @Transactional
    public String borrarEmpleadoSeccion(Long seccionId,Long empleadoId){
        Optional<EmpleadoSeccion> optionalEmpleadoSeccion=empleadoSeccionRepository.findBySeccionIdAndEmpleadoId(seccionId, empleadoId);
        if(optionalEmpleadoSeccion.isPresent()){
            empleadoSeccionRepository.deleteBySeccionIdAndEmpleadoId(seccionId, empleadoId);
            return "Se elimino corectamente.";
        }
        return "No existe la relacion";
    }


}
