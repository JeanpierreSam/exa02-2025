package pe.edu.upeu.examenu2.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "SANCION")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SANCION")
    private Long idSancion;

    @ManyToOne
    @JoinColumn(name = "ID_CLIENTE", nullable = false)
    private Cliente cliente;

    @NotBlank(message = "El tipo de sanción no puede estar vacío")
    @Column(name = "TIPO_SANCION", nullable = false)
    private String tipoSancion;

    @NotNull(message = "El número de días de sanción es obligatorio")
    @Column(name = "NRO_DIAS_SANCION", nullable = false)
    private Integer nroDiasSancion;
}
