package com.minerd.transporte.service;

import com.minerd.transporte.model.Ruta;
import com.minerd.transporte.model.Estudiante;
import com.minerd.transporte.model.Vehiculo;
import com.minerd.transporte.repository.EstudianteRepository;
import com.minerd.transporte.repository.RutaRepository;
import com.minerd.transporte.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RutaService {

    @Autowired
    private RutaRepository rutaRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private VehiculoRepository vehiculoRepository;

    public List<Ruta> listarTodas() {
        return rutaRepository.findAll();
    }

    public List<Ruta> listarActivas() {
        return rutaRepository.findByEstado("Activa");
    }

    public Ruta obtenerPorId(Long id) {
        return rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada: " + id));
    }

    public Ruta guardar(Ruta ruta) {
        return rutaRepository.save(ruta);
    }

    @Transactional
    public void eliminar(Long id) {
        Ruta ruta = rutaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ruta no encontrada: " + id));

        // Desasignar estudiantes de esta ruta antes de eliminar
        List<Estudiante> estudiantes = estudianteRepository.findAll().stream()
                .filter(e -> e.getRuta() != null && e.getRuta().getId().equals(id))
                .toList();
        for (Estudiante e : estudiantes) {
            e.setRuta(null);
            estudianteRepository.save(e);
        }

        // Desasignar vehículos de esta ruta antes de eliminar
        List<Vehiculo> vehiculos = vehiculoRepository.findAll().stream()
                .filter(v -> v.getRuta() != null && v.getRuta().getId().equals(id))
                .toList();
        for (Vehiculo v : vehiculos) {
            v.setRuta(null);
            vehiculoRepository.save(v);
        }

        rutaRepository.delete(ruta);
    }

    public long contarActivas() {
        return rutaRepository.findByEstado("Activa").size();
    }
}