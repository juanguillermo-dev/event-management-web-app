package co.edu.uniandes.dse.organizacioneventos.controllers;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import co.edu.uniandes.dse.organizacioneventos.dto.EventoDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.UsuarioEventoService;


@RestController
@RequestMapping("/usuarios")
public class UsuarioEventoController {


    @Autowired
	private UsuarioEventoService usuarioEventoService;

	@Autowired
	private ModelMapper modelMapper;

	
	@GetMapping(value = "/{usuarioId}/eventos/{eventoId}")
	@ResponseStatus(code = HttpStatus.OK)
	public EventoDetailDTO getEvento(@PathVariable("usuarioId") Long usuarioId, @PathVariable("eventoId") Long eventoId)
			throws EntityNotFoundException, IllegalOperationException {
		EventoEntity eventoEntity = usuarioEventoService.getEvento(usuarioId, eventoId);
		return modelMapper.map(eventoEntity, EventoDetailDTO.class);
	}

	
	@GetMapping(value = "/{usuarioId}/eventos")
	@ResponseStatus(code = HttpStatus.OK)
	public List<EventoDetailDTO> getEventos(@PathVariable("usuarioId") Long usuarioId) throws EntityNotFoundException {
		List<EventoEntity> eventoEntity = usuarioEventoService.getEventos(usuarioId);
		return modelMapper.map(eventoEntity, new TypeToken<List<EventoDetailDTO>>() {
		}.getType());
	}


	@PostMapping(value = "/{usuarioId}/eventos/{eventoId}")
	@ResponseStatus(code = HttpStatus.OK)
	public EventoDetailDTO addEvento(@PathVariable("usuarioId") Long usuarioId, @PathVariable("eventoId") Long eventoId)
			throws EntityNotFoundException {
                EventoEntity eventoEntity = usuarioEventoService.addEvento(usuarioId, eventoId);
		return modelMapper.map(eventoEntity, EventoDetailDTO.class);
	}


    @PutMapping(value = "/{usuarioId}/eventos")
	@ResponseStatus(code = HttpStatus.OK)
	public List<EventoDetailDTO> replaceEventos(@PathVariable("usuarioId") Long usuarioId,
			@RequestBody List<EventoDetailDTO> eventos) throws EntityNotFoundException {
		List<EventoEntity> eventosList = modelMapper.map(eventos, new TypeToken<List<EventoEntity>>() {
		}.getType());
		List<EventoEntity> result = usuarioEventoService.replaceEventos(usuarioId, eventosList);
		return modelMapper.map(result, new TypeToken<List<EventoDetailDTO>>() {
		}.getType());
	}


	

    
}


