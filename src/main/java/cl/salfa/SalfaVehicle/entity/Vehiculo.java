package cl.salfa.SalfaVehicle.entity;

import cl.salfa.SalfaVehicle.entity.enums.EstadoVehiculo;
import cl.salfa.SalfaVehicle.entity.enums.Sucursal;
import cl.salfa.SalfaVehicle.entity.enums.TipoVehiculo;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehiculos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;

    private String modelo;

    private Integer anio;

    @Enumerated(EnumType.STRING)
    private TipoVehiculo tipo;

    @Column(unique = true)
    private String patente;

    @Enumerated(EnumType.STRING)
    private EstadoVehiculo estado;

    @Enumerated(EnumType.STRING)
    private Sucursal sucursal;

    private String tallerAsignado;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

}
