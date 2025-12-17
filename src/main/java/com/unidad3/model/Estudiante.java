package com.unidad3.model;

import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "estudiantes")
public class Estudiante {
  @Id
  private String id;

  @NotBlank(message = "nombres es obligatorio")
  private String nombres;

  @NotBlank(message = "apellidos es obligatorio")
  private String apellidos;

  @Email @NotBlank(message = "email es obligatorio")
  private String email;

  @Min(15) @Max(80)
  private Integer edad;

  public Estudiante() {}

  public String getId() { return id; }
  public void setId(String id) { this.id = id; }
  public String getNombres() { return nombres; }
  public void setNombres(String nombres) { this.nombres = nombres; }
  public String getApellidos() { return apellidos; }
  public void setApellidos(String apellidos) { this.apellidos = apellidos; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public Integer getEdad() { return edad; }
  public void setEdad(Integer edad) { this.edad = edad; }
}

