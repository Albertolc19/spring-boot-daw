package com.dwes.AccesoManipulacionDatos.controller;

import com.dwes.AccesoManipulacionDatos.dto.TotalVueloRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.VueloRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Departamento;
import com.dwes.AccesoManipulacionDatos.model.Vuelo;
import com.dwes.AccesoManipulacionDatos.service.DepartamentoService;
import com.dwes.AccesoManipulacionDatos.service.VueloService;
import com.dwes.AccesoManipulacionDatos.service.VueloTotalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VueloController {
    private final VueloService vueloService;
    private final VueloTotalService vueloTotalService;

    @Autowired
    public VueloController(VueloService vueloService, VueloTotalService vueloTotalService) {
        this.vueloService = vueloService;
        this.vueloTotalService = vueloTotalService;
    }

    // Operación CREATE
    @PostMapping("/vuelo") public Vuelo saveVuelo(@Valid @RequestBody Vuelo vuelo) {return vueloService.saveVuelo(vuelo);}

    // Operación READ
    @GetMapping("/vuelo")
    public List<VueloRequestDTO> datosVuelo()
    {
        return vueloService.mostrarVuelos();
    }
    @GetMapping("/vuelo/total")
    public List<TotalVueloRequestDTO> totalDatosVuelo()
    {
        return vueloTotalService.mostrarTotal();
    }

    // Operación UPDATE
    @PutMapping("/vuelo/{id}")
    public Vuelo updateVuelo(@RequestBody Vuelo vuelo, @PathVariable("id") Long idVuelo) {return vueloService.updateVuelo(vuelo, idVuelo);}

    // Operación DELETE
    @DeleteMapping("/vuelo/{id}")
    public String deleteVueloById(@PathVariable("id") Long idVuelo) {return vueloService.deleteVuelotById(idVuelo);}
}
