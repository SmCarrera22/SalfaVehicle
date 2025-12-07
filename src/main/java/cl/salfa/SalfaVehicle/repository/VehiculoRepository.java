package cl.salfa.SalfaVehicle.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.salfa.SalfaVehicle.entity.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    
    Optional<Vehiculo> findByPatente(String patente);

}
