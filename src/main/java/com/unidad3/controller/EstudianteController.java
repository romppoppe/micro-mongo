package com.unidad3.controller;

import com.unidad3.model.Estudiante;
import com.unidad3.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

  private final EstudianteService service;

  public EstudianteController(EstudianteService service) {
    this.service = service;
  }

  @GetMapping
  public List<Estudiante> getAll() {
    return service.listar();
  }

  @GetMapping("/{id}")
  public Estudiante getById(@PathVariable String id) {
    return service.obtener(id);
  }

  @PostMapping
  public Estudiante create(@Valid @RequestBody Estudiante e) {
    return service.crear(e);
  }

  @PutMapping("/{id}")
  public Estudiante update(@PathVariable String id, @Valid @RequestBody Estudiante e) {
    return service.actualizar(id, e);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable String id) {
    service.eliminar(id);
  }
}

