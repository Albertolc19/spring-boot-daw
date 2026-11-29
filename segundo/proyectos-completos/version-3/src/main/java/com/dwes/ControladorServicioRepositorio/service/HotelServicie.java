package com.dwes.ControladorServicioRepositorio.service;

import com.dwes.ControladorServicioRepositorio.dto.HabitacionDisponibilidadRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.HabitacionRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Disponibilidad;
import com.dwes.ControladorServicioRepositorio.model.Habitacion;
import com.dwes.ControladorServicioRepositorio.repository.HabitacionRepository;
import com.dwes.ControladorServicioRepositorio.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HotelServicie {
    private final HotelRepository hotelRepository;
    private final HabitacionRepository habitacionRepository;

    @Autowired
    public HotelServicie(HotelRepository hotelRepository, HabitacionRepository habitacionRepository) {
        this.hotelRepository = hotelRepository;
        this.habitacionRepository = habitacionRepository;
    }

    private HabitacionDisponibilidadRequestDTO mapToRequestDTO(Disponibilidad disponibilidad) {

        return HabitacionDisponibilidadRequestDTO.builder()
                .id(disponibilidad.getHabitacion().getId())
                .tipoHabitacion(disponibilidad.getHabitacion().getTipo())
                .precio(disponibilidad.getHabitacion().getPrecio())
                .fecha(disponibilidad.getFecha())
                .build();
    }

    private HabitacionRequestDTO mapToRequestDTO1(Habitacion habitacion) {

        return HabitacionRequestDTO.builder()
                .id(habitacion.getId())
                .tipo(habitacion.getTipo())
                .precio(habitacion.getPrecio())
                .build();
    }

    public List<HabitacionDisponibilidadRequestDTO> buscarDisponibilidadEnRango(LocalDate fechaInicio, LocalDate fechaFin){
        List<Disponibilidad> disponibilidades= hotelRepository.findByFechaBetweenAndDisponibleTrue(fechaInicio,fechaFin);
        return disponibilidades.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }
    public List<HabitacionRequestDTO> buscarPorHabitacionPrecio(String tipo, Double precio){
    List<Habitacion> habitaciones= habitacionRepository.findByTipoAndPrecioLessThanEqual(tipo ,precio);
        return habitaciones.stream().map(this::mapToRequestDTO1).collect(Collectors.toList());
    }

}
