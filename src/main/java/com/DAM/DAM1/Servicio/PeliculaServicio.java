package com.DAM.DAM1.Servicio;

import com.DAM.DAM1.Dominio.Pelicula;
import com.DAM.DAM1.Repositorio.PeliculaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PeliculaServicio {

    private final PeliculaRepository repository;

    public List<Pelicula> obtenerTodas() {
        return repository.findAll();
    }

    public Pelicula guardar(Pelicula pelicula) {
        return repository.save(pelicula);
    }

    public void eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
    }

    public Pelicula actualizar(Long id, Pelicula nuevosDatos) {
        return repository.findById(id).map(p -> {
            p.setTitulo(nuevosDatos.getTitulo());
            p.setGenero(nuevosDatos.getGenero());
            p.setAnio(nuevosDatos.getAnio());
            return repository.save(p);
        }).orElse(null);
    }

    public Pelicula obtenerMayorRecaudacion() {
        List<Pelicula> peliculas = repository.findAll();
        if (peliculas.isEmpty())
            return null;

        Pelicula top = peliculas.get(0);
        for (Pelicula p : peliculas) {
            if (p.getRecaudacion() > top.getRecaudacion()) {
                top = p;
            }
        }
        return top;
    }
}
