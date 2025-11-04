package pe.edu.upeu.examenu2.service.impl;

import lombok.RequiredArgsConstructor;
import pe.edu.upeu.examenu2.service.service.ServiceException;
import org.springframework.stereotype.Service;
import pe.edu.upeu.examenu2.dto.ClienteDTO;
import pe.edu.upeu.examenu2.entity.Cliente;
import pe.edu.upeu.examenu2.mapper.ClienteMapper;
import pe.edu.upeu.examenu2.repository.ClienteRepository;
import pe.edu.upeu.examenu2.service.base.GenericService;
import pe.edu.upeu.examenu2.service.service.ClienteService;


import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor // 👈 Recomendado en lugar de @Autowired en campos
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    // En ClienteServiceImpl.java
    @Override
    public ClienteDTO create(ClienteDTO dto) throws ServiceException {
        try {
            // Validaciones de unicidad
            if (repository.existsByEmail(dto.getEmail())) {
                throw new ServiceException("Ya existe un cliente con el email: " + dto.getEmail());
            }
            if (repository.existsByTelefono(dto.getTelefono())) {
                throw new ServiceException("Ya existe un cliente con el teléfono: " + dto.getTelefono());
            }
            if (repository.existsByDni(dto.getDni())) {
                throw new ServiceException("Ya existe un cliente con el DNI: " + dto.getDni());
            }

            Cliente entity = mapper.toEntity(dto);
            Cliente saved = repository.save(entity);
            return mapper.toDTO(saved);

        } catch (ServiceException e) {
            throw e; // Re-lanzar excepciones de negocio
        } catch (Exception e) {
            throw new ServiceException("Error al crear cliente", e);
        }
    }

    @Override
    public ClienteDTO read(Long id) throws ServiceException {
        try {
            Optional<Cliente> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Cliente no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Cliente por ID", e);
        }
    }

    // pe.edu.upeu.examenu2.service.impl.ClienteServiceImpl
    @Override
    public ClienteDTO update(Long id, ClienteDTO dto) throws ServiceException {
        try {
            // Verificar que el cliente a actualizar exista
            if (!repository.existsById(id)) {
                throw new ServiceException("Cliente no encontrado con ID: " + id);
            }

            // Validar unicidad excluyendo al cliente actual
            if (repository.existsByEmailAndIdClienteNot(dto.getEmail(), id)) {
                throw new ServiceException("Ya existe otro cliente con el email: " + dto.getEmail());
            }
            if (repository.existsByTelefonoAndIdClienteNot(dto.getTelefono(), id)) {
                throw new ServiceException("Ya existe otro cliente con el teléfono: " + dto.getTelefono());
            }
            if (repository.existsByDniAndIdClienteNot(dto.getDni(), id)) {
                throw new ServiceException("Ya existe otro cliente con el DNI: " + dto.getDni());
            }

            // Obtener y actualizar la entidad
            Optional<Cliente> optional = repository.findById(id);
            Cliente entity = optional.get();
            entity.setDireccion(dto.getDireccion());
            entity.setTelefono(dto.getTelefono());
            entity.setNombre(dto.getNombre());
            entity.setEmail(dto.getEmail());
            entity.setDni(dto.getDni());
            entity.setFechaNacimiento(dto.getFechaNacimiento());
            entity.setFechaInscripcion(dto.getFechaInscripcion());
            entity.setFechaInteres(dto.getFechaInteres());
            entity.setEstado(dto.getEstado());

            Cliente updated = repository.save(entity);
            return mapper.toDTO(updated);

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar cliente", e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Cliente no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Cliente", e);
        }
    }

    @Override
    public List<ClienteDTO> listAll() throws ServiceException {
        try {
            List<Cliente> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Clientes", e);
        }
    }
}