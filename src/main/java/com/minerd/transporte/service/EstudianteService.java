package com.minerd.transporte.service;

import com.minerd.transporte.model.Estudiante;
import com.minerd.transporte.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    public List<Estudiante> buscar(String query) {
        if (query == null || query.isBlank()) return listarTodos();
        return estudianteRepository.buscar(query.trim());
    }

    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado: " + id));
    }

    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public void eliminar(Long id) {
        estudianteRepository.deleteById(id);
    }

    public long contarActivos() {
        return estudianteRepository.countByEstado("Activo");
    }

    public long contarTotal() {
        return estudianteRepository.count();
    }
}