package co.edu.uniandes.dse.organizacioneventos.dto;

import lombok.Data;

@Data
public class UbicacionDTO {
    private Long id;
    private float latitud;
    private float longitud;
    private ProveedorDTO proveedor;
}
