package com.freud.crud.service;

import com.freud.crud.model.Tarea;
import com.freud.crud.repository.TareaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class TareaService {

    private final TareaRepository repository;

    public TareaService(TareaRepository repository) {
        this.repository = repository;
    }

    public List<Tarea> listar() {
        return repository.findAll();
    }

    public Optional<Tarea> obtener(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Tarea crear(Tarea tarea) {
        validar(tarea);
        tarea.setId(null);              // asegura INSERT, no UPDATE
        tarea.setCompletada(false);     // una tarea nueva nace pendiente
        return repository.save(tarea);
    }

    @Transactional
    public Tarea actualizar(Long id, Tarea datos) {
        validar(datos);

        Tarea existente = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Tarea no encontrada: " + id));

        existente.setTitulo(datos.getTitulo().trim());
        existente.setDescripcion(datos.getDescripcion());
        existente.setCompletada(datos.isCompletada());

        repository.update(existente);
        return existente;
    }

    @Transactional
    public void eliminar(Long id) {
        if (repository.deleteById(id) == 0) {
            throw new NoSuchElementException("Tarea no encontrada: " + id);
        }
    }

    private void validar(Tarea tarea) {
        if (tarea == null || tarea.getTitulo() == null || tarea.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        tarea.setTitulo(tarea.getTitulo().trim());
    }
}
