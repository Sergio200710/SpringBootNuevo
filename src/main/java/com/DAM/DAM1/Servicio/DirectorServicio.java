package com.DAM.DAM1.Servicio;

import com.DAM.DAM1.Dominio.Director;
import com.DAM.DAM1.Repositorio.DirectorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DirectorServicio {

    private final DirectorRepository repository;

    public List<Director> obtenerTodos() {
        return repository.findAll();
    }

    public Director guardar(Director director) {
        return repository.save(director);
    }

    public void eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
    }

    public Director actualizar(Long id, Director nuevosDatos) {
        return repository.findById(id).map(director -> {
            director.setNombre(nuevosDatos.getNombre());
            director.setApellidos(nuevosDatos.getApellidos());
            director.setNacionalidad(nuevosDatos.getNacionalidad());
            return repository.save(director);
        }).orElse(null);
    }

    public List<Director> buscarPorNacionalidad(String nac) {
        return repository.findByNacionalidad(nac);
    }
}
