package pe.edu.upeu.examenu2.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.upeu.examenu2.dto.SancionDTO;
import pe.edu.upeu.examenu2.entity.Sancion;
import pe.edu.upeu.examenu2.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SancionMapper implements BaseMappers<Sancion, SancionDTO> {

    @Override
    public SancionDTO toDTO(Sancion entity) {
        if (entity == null) return null;

        Long idCliente = null;
        String nombreCliente = null;
        String dniCliente = null;

        if (entity.getCliente() != null) {
            idCliente = entity.getCliente().getIdCliente();
            nombreCliente = entity.getCliente().getNombre();
            dniCliente = entity.getCliente().getDni();
        }

        return new SancionDTO(
                entity.getIdSancion(),
                idCliente,
                nombreCliente,
                dniCliente,
                entity.getTipoSancion(),
                entity.getNroDiasSancion()
        );
    }

    @Override
    public Sancion toEntity(SancionDTO dto) {
        if (dto == null) return null;

        return Sancion.builder()
                .idSancion(dto.getIdSancion())
                .tipoSancion(dto.getTipoSancion())
                .nroDiasSancion(dto.getNroDiasSancion())
                .build();
        // Nota: el cliente se asigna en el servicio, no aquí
    }

    @Override
    public List<SancionDTO> toDTOs(List<Sancion> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Sancion> toEntityList(List<SancionDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}