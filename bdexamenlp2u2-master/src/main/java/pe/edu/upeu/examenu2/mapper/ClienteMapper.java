package pe.edu.upeu.examenu2.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.examenu2.dto.ClienteDTO;
import pe.edu.upeu.examenu2.entity.Cliente;
import pe.edu.upeu.examenu2.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ClienteMapper implements BaseMappers<Cliente, ClienteDTO> {

    @Override
    public ClienteDTO toDTO(Cliente entity) {
        if (entity == null) return null;
        return new ClienteDTO(
                entity.getIdCliente(),
                entity.getDireccion(),
                entity.getTelefono(),
                entity.getNombre(),
                entity.getEmail(),
                entity.getDni(),
                entity.getFechaNacimiento(),
                entity.getFechaInscripcion(),
                entity.getFechaInteres(),
                entity.getEstado()
        );
    }

    @Override
    public Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        return Cliente.builder()
                .idCliente(dto.getIdCliente())
                .direccion(dto.getDireccion())
                .telefono(dto.getTelefono())
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .dni(dto.getDni())
                .fechaNacimiento(dto.getFechaNacimiento())
                .fechaInscripcion(dto.getFechaInscripcion())
                .fechaInteres(dto.getFechaInteres())
                .estado(dto.getEstado())
                .build();
    }

    @Override
    public List<ClienteDTO> toDTOs(List<Cliente> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Cliente> toEntityList(List<ClienteDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}