package com.unidad3.controller;

import com.unidad3.model.Curso;
import com.unidad3.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

  private final CursoService service;

  public CursoController(CursoService service) {
    this.service = service;
  }

  @GetMapping
  public List<Curso> getAll() {
    return service.listar();
  }

  @GetMapping("/{id}")
  public Curso getById(@PathVariable String id) {
    return service.obtener(id);
  }

  @PostMapping
  public Curso create(@Valid @RequestBody Curso c) {
    return service.crear(c);
  }

  @PutMapping("/{id}")
  public Curso update(@PathVariable String id, @Valid @RequestBody Curso c) {
    return service.actualizar(id, c);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable String id) {
    service.eliminar(id);
  }
}
