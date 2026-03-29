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

import co.edu.uniandes.dse.organizacioneventos.dto.ServicioDTO;
import co.edu.uniandes.dse.organizacioneventos.dto.ServicioDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.PaqueteServicioService;


@RestController
@RequestMapping("/paquetes")
public class PaqueteServicioController {


    @Autowired
	private PaqueteServicioService paqueteServicioService;

	@Autowired
	private ModelMapper modelMapper;

	
	@GetMapping(value = "/{paqueteId}/servicios/{servicioId}")
	@ResponseStatus(code = HttpStatus.OK)
	public ServicioDetailDTO getServicio(@PathVariable("paqueteId") Long paqueteId, @PathVariable("servicioId") Long servicioId)
			throws EntityNotFoundException, IllegalOperationException {
		ServicioEntity servicioEntity = paqueteServicioService.getServicio(paqueteId, servicioId);
		return modelMapper.map(servicioEntity, ServicioDetailDTO.class);
	}

	
	@GetMapping(value = "/{paqueteId}/servicios")
	@ResponseStatus(code = HttpStatus.OK)
	public List<ServicioDetailDTO> getServicios(@PathVariable("paqueteId") Long paqueteId) throws EntityNotFoundException {
		List<ServicioEntity> servicioEntity = paqueteServicioService.getServicios(paqueteId);
		return modelMapper.map(servicioEntity, new TypeToken<List<ServicioDetailDTO>>() {
		}.getType());
	}


	@PostMapping(value = "/{paqueteId}/servicios/{servicioId}")
	@ResponseStatus(code = HttpStatus.OK)
	public ServicioDetailDTO addServicio(@PathVariable("paqueteId") Long paqueteId, @PathVariable("servicioId") Long servicioId)
			throws EntityNotFoundException {
		ServicioEntity servicioEntity = paqueteServicioService.addServicio(paqueteId, servicioId);
		return modelMapper.map(servicioEntity, ServicioDetailDTO.class);
	}


	@PutMapping(value = "/{paqueteId}/servicios")
	@ResponseStatus(code = HttpStatus.OK)
	public List<ServicioDetailDTO> replaceServicios(@PathVariable("paqueteId") Long paqueteId, @RequestBody List<ServicioDTO> servicios)
			throws EntityNotFoundException {
		List<ServicioEntity> entities = modelMapper.map(servicios, new TypeToken<List<ServicioEntity>>() {
		}.getType());
		List<ServicioEntity> serviciosList = paqueteServicioService.addServicios(paqueteId, entities);
		return modelMapper.map(serviciosList, new TypeToken<List<ServicioDetailDTO>>() {
		}.getType());

	}


	@DeleteMapping(value = "/{paqueteId}/servicios/{servicioId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void removeServicio(@PathVariable("paqueteId") Long paqueteId, @PathVariable("servicioId") Long servicioId)
			throws EntityNotFoundException {
        paqueteServicioService.removeServicio(paqueteId, servicioId);
	}

    
}











