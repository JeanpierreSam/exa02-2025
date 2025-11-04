package pe.edu.upeu.examenu2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ClienteDTO {
    private Long idCliente;
    private String direccion;
    private String telefono;
    private String nombre;
    private String email;
    private String dni;
    private LocalDate fechaNacimiento;
    private LocalDate fechaInscripcion;
    private LocalDate fechaInteres;
    private String estado;
}