package com.DAM.DAM1.Servicio;

import com.DAM.DAM1.Dominio.Actor;
import com.DAM.DAM1.Repositorio.ActorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class ActorServicio {

    private final ActorRepository repository;

    public List<Actor> obtenerTodos() {
        return repository.findAll();
    }

    public Actor guardar(Actor actor) {
        return repository.save(actor);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Actor actualizar(Long id, Actor nuevosDatos) {
        return repository.findById(id).map(actor -> {
            actor.setNombre(nuevosDatos.getNombre());
            actor.setApellidos(nuevosDatos.getApellidos());
            actor.setEdad(nuevosDatos.getEdad());
            return repository.save(actor);
        }).orElse(null);
    }

    public double calcularMediaEdad() {
        List<Actor> lista = repository.findAll();

        if (lista.isEmpty()) {
            return 0.0;
        }

        double sumaTotal = 0;
        for (Actor actor : lista) {
            sumaTotal = sumaTotal + actor.getEdad();
        }

        return sumaTotal / lista.size();
    }
}
