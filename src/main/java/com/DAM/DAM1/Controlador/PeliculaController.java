package com.DAM.DAM1.Controlador;

import com.DAM.DAM1.Dominio.Pelicula;
import com.DAM.DAM1.Servicio.PeliculaServicio;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
@AllArgsConstructor
public class PeliculaController {

    private final PeliculaServicio servicio;

    // --- Misión 1: CRUD ---

    @GetMapping
    public List<Pelicula> listar() {
        return servicio.obtenerTodas();
    }

    @PostMapping
    public Pelicula guardar(@Valid @RequestBody Pelicula pelicula) {
        return servicio.guardar(pelicula);
    }

    // Método para Actualizar (Necesario para Misión 1)
    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Long id, @Valid @RequestBody Pelicula pelicula) {
        return servicio.actualizar(id, pelicula);
    }

    // Método para Borrar (Necesario para Misión 1)
    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        servicio.eliminar(id);
    }

    // --- Misión 2: Análisis ---

    // Ejercicio 3: Película con mayor recaudación
    @GetMapping("/mayor-recaudacion")
    public Pelicula obtenerMayorRecaudacion() {
        return servicio.obtenerMayorRecaudacion();
    }
}