package pe.edu.upeu.examenu2.controller.general;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.examenu2.dto.ClienteDTO;
import pe.edu.upeu.examenu2.service.service.ClienteService;
import org.springframework.http.HttpStatus;
import pe.edu.upeu.examenu2.service.service.ServiceException;
import pe.edu.upeu.examenu2.service.service.SancionService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/clientes")
@CrossOrigin(origins = "http://localhost:8080")
public class ClienteController {
    private final ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listAll() throws ServiceException {
        return ResponseEntity.ok(clienteService.listAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> read(@PathVariable Long id) throws ServiceException {
        ClienteDTO dto = clienteService.read(id);
        return ResponseEntity.ok(dto);
    }
    @PostMapping
    public ResponseEntity<ClienteDTO> create(@RequestBody ClienteDTO clienteDTO) throws ServiceException {
        ClienteDTO created = clienteService.create(clienteDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> update(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) throws ServiceException {
        ClienteDTO updated = clienteService.update(id, clienteDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        clienteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
