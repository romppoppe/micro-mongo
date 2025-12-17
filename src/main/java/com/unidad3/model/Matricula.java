package com.unidad3.model;

import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "matriculas")
public class Matricula {
  @Id
  private String id;

  @NotBlank(message = "estudianteId es obligatorio")
  private String estudianteId;

  @NotBlank(message = "cursoId es obligatorio")
  private String cursoId;

  @NotNull(message = "fecha es obligatoria")
  private LocalDate fecha;

  @Min(value = 0, message = "notaFinal mÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â­nima 0")
  @Max(value = 100, message = "notaFinal mÃƒÆ’Ã†â€™Ãƒâ€ Ã¢â‚¬â„¢ÃƒÆ’Ã¢â‚¬Å¡Ãƒâ€šÃ‚Â¡xima 100")
  private Integer notaFinal;

  public Matricula() {}

  public String getId() { return id; }
  public void setId(String id) { this.id = id; }
  public String getEstudianteId() { return estudianteId; }
  public void setEstudianteId(String estudianteId) { this.estudianteId = estudianteId; }
  public String getCursoId() { return cursoId; }
  public void setCursoId(String cursoId) { this.cursoId = cursoId; }
  public LocalDate getFecha() { return fecha; }
  public void setFecha(LocalDate fecha) { this.fecha = fecha; }
  public Integer getNotaFinal() { return notaFinal; }
  public void setNotaFinal(Integer notaFinal) { this.notaFinal = notaFinal; }
}
