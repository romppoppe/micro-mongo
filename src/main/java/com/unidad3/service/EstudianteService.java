package com.unidad3.service;

import com.unidad3.model.Estudiante;
import com.unidad3.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {
  private final EstudianteRepository repo;

  public EstudianteService(EstudianteRepository repo) {
    this.repo = repo;
  }

  public List<Estudiante> listar() { return repo.findAll(); }

  public Estudiante obtener(String id) {
    return repo.findById(id).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
  }

  public Estudiante crear(Estudiante e) {
    e.setId(null);
    return repo.save(e);
  }

  public Estudiante actualizar(String id, Estudiante e) {
    Estudiante actual = obtener(id);
    actual.setNombres(e.getNombres());
    actual.setApellidos(e.getApellidos());
    actual.setEmail(e.getEmail());
    actual.setEdad(e.getEdad());
    return repo.save(actual);
  }

  public void eliminar(String id) {
    repo.deleteById(id);
  }
}

