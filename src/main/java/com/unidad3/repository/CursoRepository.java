package com.unidad3.repository;

import com.unidad3.model.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CursoRepository extends MongoRepository<Curso, String> {
  Optional<Curso> findByCodigo(String codigo);
}
