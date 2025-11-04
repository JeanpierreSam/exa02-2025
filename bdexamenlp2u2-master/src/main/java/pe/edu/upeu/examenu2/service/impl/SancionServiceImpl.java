package pe.edu.upeu.examenu2.service.impl;

import lombok.RequiredArgsConstructor;
import pe.edu.upeu.examenu2.service.service.ServiceException;
import org.springframework.stereotype.Service;
import pe.edu.upeu.examenu2.dto.SancionDTO;
import pe.edu.upeu.examenu2.entity.Sancion;
import pe.edu.upeu.examenu2.mapper.SancionMapper;
import pe.edu.upeu.examenu2.repository.ClienteRepository;
import pe.edu.upeu.examenu2.repository.SancionRepository;
import pe.edu.upeu.examenu2.service.base.GenericService;
import pe.edu.upeu.examenu2.service.service.SancionService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SancionServiceImpl implements SancionService {

    private final SancionRepository repository;
    private final SancionMapper mapper;
    private final ClienteRepository clienteRepository;

    @Override
    public SancionDTO create(SancionDTO dto) throws ServiceException {
        try {
            if (dto.getIdCliente() == null) {
                throw new ServiceException("ID de cliente es obligatorio");
            }

            if (!clienteRepository.existsById(dto.getIdCliente())) {
                throw new ServiceException("Cliente no encontrado con ID: " + dto.getIdCliente());
            }

            Sancion entity = mapper.toEntity(dto);
            entity.setCliente(clienteRepository.getReferenceById(dto.getIdCliente()));
            Sancion saved = repository.save(entity);
            return mapper.toDTO(saved);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al crear sanción", e);
        }
    }

    @Override
    public SancionDTO read(Long id) throws ServiceException {
        try {
            Optional<Sancion> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Sanción no encontrada con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar sanción por ID", e);
        }
    }

    @Override
    public SancionDTO update(Long id, SancionDTO dto) throws ServiceException {
        try {
            Optional<Sancion> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Sanción no encontrada con ID: " + id);
            }

            if (dto.getIdCliente() == null) {
                throw new ServiceException("ID de cliente es obligatorio");
            }

            if (!clienteRepository.existsById(dto.getIdCliente())) {
                throw new ServiceException("Cliente no encontrado con ID: " + dto.getIdCliente());
            }

            Sancion entity = optional.get();
            entity.setTipoSancion(dto.getTipoSancion());
            entity.setNroDiasSancion(dto.getNroDiasSancion());
            entity.setCliente(clienteRepository.getReferenceById(dto.getIdCliente()));

            Sancion updated = repository.save(entity);
            return mapper.toDTO(updated);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar sanción", e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Sanción no encontrada con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar sanción", e);
        }
    }

    @Override
    public List<SancionDTO> listAll() throws ServiceException {
        try {
            List<Sancion> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar sanciones", e);
        }
    }
}