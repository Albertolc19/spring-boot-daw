package com.dwes.AccesoManipulacionDatos.service;

import com.dwes.AccesoManipulacionDatos.dto.LibroRequestDTO;
import com.dwes.AccesoManipulacionDatos.dto.LibrosCantidadRequestDTO;
import com.dwes.AccesoManipulacionDatos.model.Libro;
import com.dwes.AccesoManipulacionDatos.repository.BibliotecaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class BibliotecaService {
    private final BibliotecaRepository bibliotecaRepository;

    private LibroRequestDTO mapToRequestDTO(Libro libro) {
        return LibroRequestDTO.builder().titulo(libro.getTitulo()).autor(libro.getAutor()).build();
    }

    private LibrosCantidadRequestDTO mapToRequestDTOCantidad(List<Libro> libros) {
        int cantidadLibros=0;
        for (int i = 0; i < libros.size() ; i++) {
            cantidadLibros+=libros.get(i).getCantidad();
        }
        List<LibroRequestDTO> libroRequestDTOS= libros.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
        return LibrosCantidadRequestDTO.builder().libros(libroRequestDTOS).cantidadTotal(cantidadLibros).build();
    }

    public BibliotecaService(BibliotecaRepository bibliotecaRepository) {
        this.bibliotecaRepository = bibliotecaRepository;
    }

    // operation CREATE
    public Libro saveLibro(Libro libro) {
        return bibliotecaRepository.save(libro);
    }


    // operation UPDATE
    public Libro updateBiblioteca(Libro libro, Long idlibro) {
        Libro depDB= bibliotecaRepository.findById(idlibro).get();

        if (Objects.nonNull(libro.getTitulo()) && !"".equalsIgnoreCase(libro.getTitulo())) {
            depDB.setTitulo(libro.getTitulo());
        }

        if (Objects.nonNull(libro.getPaginas()) && libro.getPaginas()>=1) {
            depDB.setPaginas(libro.getPaginas());
        }

        if (Objects.nonNull(libro.getAutor())
                && !"".equalsIgnoreCase(
                libro.getAutor())) {
            depDB.setAutor(
                    libro.getAutor());
        }

        if (Objects.nonNull(libro.getCantidad()) && libro.getCantidad() <= 0) {depDB.setCantidad(libro.getCantidad());
        }

        return bibliotecaRepository.save(depDB);
    }

    // Delete operation
    public void deleteDepartmentById(Long idbiblioteca)
    {
        bibliotecaRepository.deleteById(idbiblioteca);
    }

    // Select
    public List<LibroRequestDTO> encontrarTodos() {
        List<Libro> libros = bibliotecaRepository.findAll();
        return libros.stream().map(this::mapToRequestDTO).collect(Collectors.toList());
    }

    public LibroRequestDTO encontrarPorId(Long id) {
        Libro libros = bibliotecaRepository.findById(id).orElse(null);
        return mapToRequestDTO(libros);
    }

    public LibrosCantidadRequestDTO getLibrosYCantidadTotal(){
        List<Libro> libros = bibliotecaRepository.findAll();
        return mapToRequestDTOCantidad(libros);
    }
}
