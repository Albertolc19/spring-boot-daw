package com.dwes.ControladorServicioRepositorio.controller;

import com.dwes.ControladorServicioRepositorio.dto.HabitacionDisponibilidadRequestDTO;
import com.dwes.ControladorServicioRepositorio.dto.HabitacionRequestDTO;
import com.dwes.ControladorServicioRepositorio.service.HotelServicie;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
public class HotelController {
    private final HotelServicie hotelServicie;

    public HotelController(HotelServicie hotelServicie) {
        this.hotelServicie = hotelServicie;
    }

    @GetMapping("/buscarTipoHabitacionPrecio")
    public List<HabitacionRequestDTO> buscarTipoHabilidadPrecio(
            @RequestParam String tipo,
            @RequestParam Double precio) {
        return hotelServicie.buscarPorHabitacionPrecio(tipo, precio);
    }

    @GetMapping("/buscarFechas")
    public List<HabitacionDisponibilidadRequestDTO> buscarDisponibilidadEnRango(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaInicio,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaFin) {
        return hotelServicie.buscarDisponibilidadEnRango(fechaInicio, fechaFin);
    }

}
