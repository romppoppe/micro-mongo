package com.unidad3.service;

import com.unidad3.model.Matricula;
import com.unidad3.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

  private final MatriculaRepository repo;

  public MatriculaService(MatriculaRepository repo) {
    this.repo = repo;
  }

  public List<Matricula> listar() {
    return repo.findAll();
  }

  public Matricula obtener(String id) {
    return repo.findById(id)
      .orElseThrow(() -> new RuntimeException("MatrÃƒÂ­cula no encontrada"));
  }

  public Matricula crear(Matricula m) {
    m.setId(null);
    return repo.save(m);
  }

  public Matricula actualizar(String id, Matricula m) {
    Matricula actual = obtener(id);
    actual.setEstudianteId(m.getEstudianteId());
    actual.setCursoId(m.getCursoId());
    actual.setFecha(m.getFecha());
    actual.setNotaFinal(m.getNotaFinal());
    return repo.save(actual);
  }

  public void eliminar(String id) {
    repo.deleteById(id);
  }

  public List<Matricula> porEstudiante(String estudianteId) {
    return repo.findByEstudianteId(estudianteId);
  }

  public List<Matricula> porCurso(String cursoId) {
    return repo.findByCursoId(cursoId);
  }
}
