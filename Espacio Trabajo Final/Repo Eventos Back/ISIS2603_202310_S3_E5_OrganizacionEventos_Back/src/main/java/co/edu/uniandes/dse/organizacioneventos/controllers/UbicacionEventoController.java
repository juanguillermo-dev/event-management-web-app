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


import co.edu.uniandes.dse.organizacioneventos.dto.EventoDTO;
import co.edu.uniandes.dse.organizacioneventos.dto.EventoDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.UbicacionEventoService;

@RestController
@RequestMapping("/ubicaciones")
public class UbicacionEventoController {
    
    @Autowired
	private UbicacionEventoService ubicacionEventoService;

	@Autowired
	private ModelMapper modelMapper;

    @PostMapping(value = "/{ubicacionId}/eventos/{eventoId}")
	@ResponseStatus(code = HttpStatus.OK)
	public EventoDTO addevento(@PathVariable("ubicacionId") Long ubicacionId, @PathVariable("eventoId") Long eventoId) throws EntityNotFoundException {
		EventoEntity eventoEntity = ubicacionEventoService.addEvento(eventoId, ubicacionId);
		return modelMapper.map(eventoEntity, EventoDTO.class);
	}

    @GetMapping(value = "/{ubicacionId}/eventos")
	@ResponseStatus(code = HttpStatus.OK)
	public List<EventoDetailDTO> getEventos(@PathVariable("ubicacionId") Long ubicacionId) throws EntityNotFoundException {
		List<EventoEntity> bookList = ubicacionEventoService.getEventos(ubicacionId);
		return modelMapper.map(bookList, new TypeToken<List<EventoDetailDTO>>() {}.getType());
	}

    @GetMapping(value = "/{ubicacionId}/eventos/{eventoId}")
	@ResponseStatus(code = HttpStatus.OK)
	public EventoDetailDTO getEvento(@PathVariable("ubicacionId") Long ubicacionId, @PathVariable("eventoId") Long eventoId) throws EntityNotFoundException, IllegalOperationException {
		EventoEntity eventoEntity = ubicacionEventoService.getEvento(ubicacionId, eventoId);
		return modelMapper.map(eventoEntity, EventoDetailDTO.class);
	}
    
    @PutMapping(value = "/{ubicacionId}/eventos")
	@ResponseStatus(code = HttpStatus.OK)
	public List<EventoDetailDTO> replaceEventos(@PathVariable("ubicacionId") Long ubicacionId, @RequestBody List<EventoDetailDTO> eventos) throws EntityNotFoundException {
        List<EventoEntity> eventosList = modelMapper.map(eventos, new TypeToken<List<EventoEntity>>() {}.getType());
		List<EventoEntity> result = ubicacionEventoService.replaceEventos(ubicacionId, eventosList);
		return modelMapper.map(result, new TypeToken<List<EventoDetailDTO>>() {}.getType());
	}

}
