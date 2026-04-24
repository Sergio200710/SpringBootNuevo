package com.DAM.DAM1.Controlador;

import com.DAM.DAM1.Dominio.Director;
import com.DAM.DAM1.Servicio.DirectorServicio;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/directores")
@AllArgsConstructor
public class DirectorController {

    private final DirectorServicio servicio;

    @GetMapping
    public List<Director> listar() {
        return servicio.obtenerTodos();
    }

    @PostMapping
    public Director crear(@Valid @RequestBody Director director) {
        return servicio.guardar(director);
    }

    @PutMapping("/{id}")
    public Director editar(@PathVariable Long id, @Valid @RequestBody Director director) {
        return servicio.actualizar(id, director);
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        servicio.eliminar(id);
    }

    @GetMapping("/buscar/{nac}")
    public List<Director> filtrarPorNac(@PathVariable String nac) {
        return servicio.buscarPorNacionalidad(nac);
    }
}
