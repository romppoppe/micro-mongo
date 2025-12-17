package com.unidad3.service;

import com.unidad3.model.Curso;
import com.unidad3.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {
  private final CursoRepository repo;

  public CursoService(CursoRepository repo) {
    this.repo = repo;
  }

  public List<Curso> listar() {
    return repo.findAll();
  }

  public Curso obtener(String id) {
    return repo.findById(id)
      .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
  }

  public Curso crear(Curso c) {
    c.setId(null);
    return repo.save(c);
  }

  public Curso actualizar(String id, Curso c) {
    Curso actual = obtener(id);
    actual.setNombre(c.getNombre());
    actual.setCodigo(c.getCodigo());
    actual.setCreditos(c.getCreditos());
    return repo.save(actual);
  }

  public void eliminar(String id) {
    repo.deleteById(id);
  }
}
