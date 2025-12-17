package com.unidad3.repository;

import com.unidad3.model.Matricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {
  List<Matricula> findByEstudianteId(String estudianteId);
  List<Matricula> findByCursoId(String cursoId);
}
