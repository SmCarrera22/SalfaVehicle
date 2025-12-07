package cl.salfa.SalfaVehicle.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.salfa.SalfaVehicle.dto.VehiculoDTO;
import cl.salfa.SalfaVehicle.service.VehiculoService;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/vehiculos")
@RequiredArgsConstructor
@CrossOrigin("*")
public class VehiculoController {

    private final VehiculoService service;

    @GetMapping
    public ResponseEntity<List<VehiculoDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculoDTO> getById(@PathVariable Long id) {
        VehiculoDTO dto = service.getById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @GetMapping("/patente/{patente}")
    public ResponseEntity<VehiculoDTO> getByPatente(@PathVariable String patente) {
        VehiculoDTO dto = service.getByPatente(patente);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<VehiculoDTO> create(@RequestBody VehiculoDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehiculoDTO> update(@PathVariable Long id, @RequestBody VehiculoDTO dto) {
        VehiculoDTO updated = service.update(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
    
}
