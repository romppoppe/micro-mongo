package com.unidad3.controller;

import com.unidad3.model.Matricula;
import com.unidad3.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

  private final MatriculaService service;

  public MatriculaController(MatriculaService service) {
    this.service = service;
  }

  @GetMapping
  public List<Matricula> getAll() {
    return service.listar();
  }

  @GetMapping("/{id}")
  public Matricula getById(@PathVariable String id) {
    return service.obtener(id);
  }

  @PostMapping
  public Matricula create(@Valid @RequestBody Matricula m) {
    return service.crear(m);
  }

  @PutMapping("/{id}")
  public Matricula update(@PathVariable String id, @Valid @RequestBody Matricula m) {
    return service.actualizar(id, m);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable String id) {
    service.eliminar(id);
  }

  @GetMapping("/por-estudiante/{estudianteId}")
  public List<Matricula> byEstudiante(@PathVariable String estudianteId) {
    return service.porEstudiante(estudianteId);
  }

  @GetMapping("/por-curso/{cursoId}")
  public List<Matricula> byCurso(@PathVariable String cursoId) {
    return service.porCurso(cursoId);
  }
}
