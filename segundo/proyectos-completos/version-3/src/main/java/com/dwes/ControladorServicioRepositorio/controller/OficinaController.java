package com.dwes.ControladorServicioRepositorio.controller;

import com.dwes.ControladorServicioRepositorio.dto.OficinaRequestDTO;
import com.dwes.ControladorServicioRepositorio.model.Oficina;
import com.dwes.ControladorServicioRepositorio.service.OficinaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/oficinas")
public class OficinaController {
        private final OficinaService oficinaService;

        public OficinaController(OficinaService oficinaService) {
            this.oficinaService = oficinaService;
        }

        @GetMapping("/{id}")
        public List<OficinaRequestDTO> buscarPorId(@PathVariable Long id) {
            return oficinaService.buscarPorId(id);
        }

        @GetMapping
        public List<OficinaRequestDTO> buscarTodas() {
            return oficinaService.findAllByOficina();
        }
    }

