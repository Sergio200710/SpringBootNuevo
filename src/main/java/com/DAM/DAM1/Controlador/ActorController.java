package com.DAM.DAM1.Controlador;

import com.DAM.DAM1.Dominio.Actor;
import com.DAM.DAM1.Servicio.ActorServicio;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/actores")
@AllArgsConstructor
public class ActorController {

    private final ActorServicio servicio;

    // READ: Listar todos
    @GetMapping
    public List<Actor> listar() {
        return servicio.obtenerTodos();
    }

    // CREATE: Guardar nuevo
    @PostMapping
    public Actor guardar(@Valid @RequestBody Actor actor) {

        return servicio.guardar(actor);
    }

    // UPDATE: Modificar uno existente (Misión I)
    @PutMapping("/{id}")
    public Actor actualizar(@PathVariable Long id, @Valid @RequestBody Actor actor) {
        // El servicio se encarga de la lógica de actualización
        return servicio.actualizar(id, actor);
    }

    // DELETE: Borrar uno (Misión I)
    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        servicio.eliminar(id);
    }

    // ANALÍTICA: Ejercicio 4 (Media de edad)
    @GetMapping("/media-edad")
    public double obtenerMedia() {
        return servicio.calcularMediaEdad();
    }
}
