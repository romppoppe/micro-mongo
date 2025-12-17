package com.unidad3.repository;

import com.unidad3.model.Estudiante;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface EstudianteRepository extends MongoRepository<Estudiante, String> {
  Optional<Estudiante> findByEmail(String email);
}

