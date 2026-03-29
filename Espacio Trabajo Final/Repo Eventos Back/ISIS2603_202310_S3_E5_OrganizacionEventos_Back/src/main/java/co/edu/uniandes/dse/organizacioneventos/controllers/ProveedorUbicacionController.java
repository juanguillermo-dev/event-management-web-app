package co.edu.uniandes.dse.organizacioneventos.controllers;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import co.edu.uniandes.dse.organizacioneventos.dto.UbicacionDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.ProveedorUbicacionService;

@RestController
@RequestMapping("/proveedores")
public class ProveedorUbicacionController {
    
    @Autowired
    private ProveedorUbicacionService proveedorUbicacionService;

    @Autowired
	private ModelMapper modelMapper;

    @GetMapping(value = "/{proveedorId}/ubicaciones/{ubicacionId}")
    @ResponseStatus(code = HttpStatus.OK)
    public UbicacionDetailDTO getUbicacion(@PathVariable("proveedorId") Long proveedorId, @PathVariable("ubicacionId") Long ubicacionId)
        throws EntityNotFoundException, IllegalOperationException{
            UbicacionEntity ubicacionEntity = proveedorUbicacionService.getUbicacion(proveedorId, ubicacionId);
            return modelMapper.map(ubicacionEntity,UbicacionDetailDTO.class);
        }
    
    @GetMapping(value = "/{proveedorId}/ubicaciones")
    @ResponseStatus(code = HttpStatus.OK)
    public List<UbicacionDetailDTO> getUbicaciones(@PathVariable("proveedorId") Long proveedorId) throws EntityNotFoundException {
        List<UbicacionEntity> ubicacionEntity = proveedorUbicacionService.getUbicaciones(proveedorId);
        return modelMapper.map(ubicacionEntity, new TypeToken<List<UbicacionDetailDTO>>() {
        }.getType());
    }

    @PostMapping(value = "/{proveedorId}/ubicaciones/{ubicacionId}")
	@ResponseStatus(code = HttpStatus.OK)
	public UbicacionDetailDTO addUbicacion(@PathVariable("proveedorId") Long proveedorId, @PathVariable("ubicacionId") Long ubicacionId)
			throws EntityNotFoundException {
		UbicacionEntity ubicacionEntity = proveedorUbicacionService.addUbicacionToProveedor(ubicacionId, proveedorId);
		return modelMapper.map(ubicacionEntity, UbicacionDetailDTO.class);
	}
    @PutMapping(value = "/{proveedorId}/ubicaciones}")
    @ResponseStatus(code = HttpStatus.OK)
    public List<UbicacionDetailDTO> replacUbicaciones(@PathVariable("proveedorId") Long proveedorId, @RequestBody List<UbicacionDetailDTO> ubicaciones) throws EntityNotFoundException, IllegalOperationException{
        List<UbicacionEntity> ubicacionList = modelMapper.map(ubicaciones, new TypeToken<List<UbicacionEntity>>() {}.getType());
        List<UbicacionEntity> result = proveedorUbicacionService.replaceUbicaciones(proveedorId, ubicacionList);
        return modelMapper.map(result, new TypeToken<List<UbicacionDetailDTO>>() {}.getType());
    }
    @DeleteMapping(value = "{proveedorId}/ubicaciones/{ubicacionId}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void removeUbicacion(@PathVariable("proveedorId") Long proveedorId, @PathVariable("ubicacionId") Long ubicacionId) throws EntityNotFoundException{
        proveedorUbicacionService.removeUbicacion(proveedorId, ubicacionId);
    }
}
