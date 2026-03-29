package co.edu.uniandes.dse.organizacioneventos.controllers;

import java.util.List;

import org.modelmapper.ModelMapper;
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

import co.edu.uniandes.dse.organizacioneventos.dto.ProveedorDTO;
import co.edu.uniandes.dse.organizacioneventos.dto.ProveedorDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.ServicioProveedorService;
import org.modelmapper.TypeToken;

@RestController
@RequestMapping("/servicios")
public class ServicioProveedorController {

    @Autowired
	private ServicioProveedorService servicioProveedorService;

	@Autowired
	private ModelMapper modelMapper;

    @GetMapping(value = "/{servicioId}/proveedores/{proveedorId}")
	@ResponseStatus(code = HttpStatus.OK)
	public ProveedorDetailDTO getProveedor(@PathVariable("servicioId") Long servicioId, @PathVariable("proveedorId") Long proveedorId)
			throws EntityNotFoundException, IllegalOperationException {
		ProveedorEntity proveedorEntity = servicioProveedorService.getproveedor(servicioId, proveedorId);
		return modelMapper.map(proveedorEntity, ProveedorDetailDTO.class);
	}

    @GetMapping(value = "/{servicioId}/proveedores")
	@ResponseStatus(code = HttpStatus.OK)
	public List<ProveedorDetailDTO> getProveedores(@PathVariable("servicioId") Long servicioId) throws EntityNotFoundException {
		List<ProveedorEntity> proveedorEntity = servicioProveedorService.getProveedores(servicioId);
		return modelMapper.map(proveedorEntity, new TypeToken<List<ProveedorDetailDTO>>() {
		}.getType());
	}
    
    @PostMapping(value = "/{servicioId}/proveedores/{proveedorId}")
	@ResponseStatus(code = HttpStatus.OK)
	public ProveedorDetailDTO addProveedor(@PathVariable("servicioId") Long servicioId, @PathVariable("proveedorId") Long proveedorId)
			throws EntityNotFoundException {
		ProveedorEntity proveedorEntity = servicioProveedorService.addProveedor(servicioId, proveedorId);
		return modelMapper.map(proveedorEntity, ProveedorDetailDTO.class);
	}

    @PutMapping(value = "/{authorId}/books")
	@ResponseStatus(code = HttpStatus.OK)
	public List<ProveedorDetailDTO> replaceProveedores(@PathVariable("authorId") Long authorId, @RequestBody List<ProveedorDTO> proveedores)
			throws EntityNotFoundException {
		List<ProveedorEntity> entities = modelMapper.map(proveedores, new TypeToken<List<ProveedorEntity>>() {
		}.getType());
		List<ProveedorEntity> proveedoresList = servicioProveedorService.addProveedores(authorId, entities);
		return modelMapper.map(proveedoresList, new TypeToken<List<ProveedorDetailDTO>>() {
		}.getType());

	}

    @DeleteMapping(value = "/{servicioId}/proveedores/{proveedorId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void removeBook(@PathVariable("servicioId") Long servicioId, @PathVariable("proveedorId") Long proveedorId)
			throws EntityNotFoundException {
        servicioProveedorService.removeProveedor(servicioId, proveedorId);
	}
}
