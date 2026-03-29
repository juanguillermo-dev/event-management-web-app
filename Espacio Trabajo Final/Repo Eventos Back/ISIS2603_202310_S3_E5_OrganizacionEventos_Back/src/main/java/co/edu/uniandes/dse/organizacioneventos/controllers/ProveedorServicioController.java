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
import co.edu.uniandes.dse.organizacioneventos.dto.ServicioDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.ProveedorServicioService;

@RestController
@RequestMapping("/proveedores")
public class ProveedorServicioController {

    
    @Autowired
    private ProveedorServicioService proveedorServicioService;


    @Autowired
	private ModelMapper modelMapper;


    @GetMapping(value = "/{proveedorId}/servicios/{servicioId}")
    @ResponseStatus(code = HttpStatus.OK)
    public ServicioDetailDTO getServicio(@PathVariable("proveedorId") Long proveedorId, @PathVariable("servicioId") Long servicioId)
        throws EntityNotFoundException, IllegalOperationException{
            ServicioEntity servicioEntity = proveedorServicioService.getServicio(proveedorId, servicioId);
            return modelMapper.map(servicioEntity,ServicioDetailDTO.class);
        }


    @GetMapping(value = "/{proveedorId}/servicios")
    @ResponseStatus(code = HttpStatus.OK)
    public List<ServicioDetailDTO> getServicios(@PathVariable("proveedorId") Long proveedorId) throws EntityNotFoundException {
        List<ServicioEntity> servicioEntity = proveedorServicioService.getServicios(proveedorId);
        return modelMapper.map(servicioEntity, new TypeToken<List<ServicioDetailDTO>>() {
        }.getType());
    }


    @PostMapping(value = "/{proveedorId}/servicios/{servicioId}")
	@ResponseStatus(code = HttpStatus.OK)
	public ServicioDetailDTO addServicio(@PathVariable("proveedorId") Long proveedorId, @PathVariable("servicioId") Long servicioId)
			throws EntityNotFoundException {
		ServicioEntity servicioEntity = proveedorServicioService.addServicio(proveedorId, servicioId);
		return modelMapper.map(servicioEntity, ServicioDetailDTO.class);
	}


    @PutMapping(value = "/{proveedorId}/servicios}")
    @ResponseStatus(code = HttpStatus.OK)
    public List<ServicioDetailDTO> replaceServicios(@PathVariable("proveedorId") Long proveedorId, @RequestBody List<ServicioDetailDTO> servicios) throws EntityNotFoundException, IllegalOperationException{
        List<ServicioEntity> serviciosList = modelMapper.map(servicios, new TypeToken<List<ServicioEntity>>() {}.getType());
        List<ServicioEntity> result = proveedorServicioService.replaceServicios(proveedorId, serviciosList);
        return modelMapper.map(result, new TypeToken<List<ServicioDetailDTO>>() {}.getType());
    }


    @DeleteMapping(value = "{proveedorId}/servicios/{servicioId}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void removeServicio(@PathVariable("proveedorId") Long proveedorId, @PathVariable("servicioId") Long servicioId) throws EntityNotFoundException{
        proveedorServicioService.removeServicio(proveedorId, servicioId);
    }

    
}
