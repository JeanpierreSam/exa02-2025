// pe.edu.upeu.examenu2.dto.SancionDTO
package pe.edu.upeu.examenu2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SancionDTO {
    private Long idSancion;
    private Long idCliente;
    private String nombreCliente;
    private String dniCliente;
    private String tipoSancion;
    private Integer nroDiasSancion;
}