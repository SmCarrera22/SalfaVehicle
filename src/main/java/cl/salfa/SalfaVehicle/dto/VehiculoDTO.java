package cl.salfa.SalfaVehicle.dto;

import cl.salfa.SalfaVehicle.entity.enums.EstadoVehiculo;
import cl.salfa.SalfaVehicle.entity.enums.Sucursal;
import cl.salfa.SalfaVehicle.entity.enums.TipoVehiculo;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehiculoDTO {

    private Long id;
    private String marca;
    private String modelo;
    private Integer anio;
    private TipoVehiculo tipo;
    private String patente;
    private EstadoVehiculo estado;
    private Sucursal sucursal;
    private String tallerAsignado;
    private String observaciones;
    
}
