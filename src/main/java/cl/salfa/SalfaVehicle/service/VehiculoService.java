package cl.salfa.SalfaVehicle.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.salfa.SalfaVehicle.dto.VehiculoDTO;
import cl.salfa.SalfaVehicle.entity.Vehiculo;
import cl.salfa.SalfaVehicle.mapper.VehiculoMapper;
import cl.salfa.SalfaVehicle.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository repository;

    public List<VehiculoDTO> getAll() {
        return repository.findAll()
            .stream()
            .map(VehiculoMapper::toDto)
            .toList();
    }

    public VehiculoDTO getById(Long id) {
        return repository.findById(id)
            .map(VehiculoMapper::toDto)
            .orElse(null);
    }

    public VehiculoDTO getByPatente(String patente) {
        return repository.findByPatente(patente)
            .map(VehiculoMapper::toDto)
            .orElse(null);
    }

    public VehiculoDTO create(VehiculoDTO dto) {
        Vehiculo entity = VehiculoMapper.toEntity(dto);
        Vehiculo saved = repository.save(entity);
        return VehiculoMapper.toDto(saved);
    }

    public VehiculoDTO update(Long id, VehiculoDTO dto) {
        Vehiculo entity = repository.findById(id).orElse(null);
        if (entity == null) return null;

        VehiculoMapper.updateEntity(entity, dto);
        Vehiculo updated = repository.save(entity);

        return VehiculoMapper.toDto(updated);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;

        repository.deleteById(id);
        return true;
    }
    
}
