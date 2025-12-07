package cl.salfa.SalfaVehicle.mapper;

import cl.salfa.SalfaVehicle.dto.VehiculoDTO;
import cl.salfa.SalfaVehicle.entity.Vehiculo;

public class VehiculoMapper {

    public static VehiculoDTO toDto(Vehiculo v) {
        if (v == null) return null;

        return VehiculoDTO.builder()
            .id(v.getId())
            .marca(v.getMarca())
            .modelo(v.getModelo())
            .anio(v.getAnio())
            .tipo(v.getTipo())
            .patente(v.getPatente())
            .estado(v.getEstado())
            .sucursal(v.getSucursal())
            .tallerAsignado(v.getTallerAsignado())
            .observaciones(v.getObservaciones())
            .build();
    }

    public static Vehiculo toEntity(VehiculoDTO dto) {
        if (dto == null) return null;

        return Vehiculo.builder()
        .id(dto.getId())
                .marca(dto.getMarca())
                .modelo(dto.getModelo())
                .anio(dto.getAnio())
                .tipo(dto.getTipo())
                .patente(dto.getPatente())
                .estado(dto.getEstado())
                .sucursal(dto.getSucursal())
                .tallerAsignado(dto.getTallerAsignado())
                .observaciones(dto.getObservaciones())
                .build();
    }

    public static void updateEntity(Vehiculo entity, VehiculoDTO dto) {
        entity.setMarca(dto.getMarca());
        entity.setModelo(dto.getModelo());
        entity.setAnio(dto.getAnio());
        entity.setTipo(dto.getTipo());
        entity.setPatente(dto.getPatente());
        entity.setEstado(dto.getEstado());
        entity.setSucursal(dto.getSucursal());
        entity.setTallerAsignado(dto.getTallerAsignado());
        entity.setObservaciones(dto.getObservaciones());
    }
    
}
