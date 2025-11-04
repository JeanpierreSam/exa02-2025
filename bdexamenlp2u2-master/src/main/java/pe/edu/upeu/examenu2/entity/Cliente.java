package pe.edu.upeu.examenu2.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "CLIENTE")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDCLIENTE")
    private Long idCliente;

    @NotBlank(message = "La dirección no puede estar vacía")
    @Column(name = "DIRECCION", nullable = false)
    private String direccion;

    @NotBlank(message = "El teléfono no puede estar vacío")
    @Size(max = 11, message = "El teléfono no puede tener más de 11 caracteres")
    @Column(name = "TELEFONO", length = 11, nullable = false)
    private String telefono;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    @NotBlank(message = "El email no puede estar vacío")
    @Column(name = "EMAIL", nullable = false)
    private String email;

    @NotBlank(message = "El dni no puede estar vacío")
    @Size(min = 8, max = 8, message = "El DNI debe tener exactamente 8 caracteres")
    @Column(name = "DNI", length = 8, nullable = false)
    private String dni;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Column(name = "FECHANACIMIENTO", nullable = false)
    private LocalDate fechaNacimiento;

    @NotNull(message = "La fecha de inscripcion es obligatoria")
    @Column(name = "FECHAINSCRIPCION", nullable = false)
    private LocalDate fechaInscripcion;

    @NotNull(message = "La fecha de interés es obligatoria")
    @Column(name = "FECHAINTERES", nullable = false)
    private LocalDate fechaInteres;

    @NotNull(message = "El estado es obligatorio")
    @Column(name = "ESTADO", nullable = false)
    private String estado;
}
