package co.edu.uniandes.dse.organizacioneventos.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import co.edu.uniandes.dse.organizacioneventos.dto.EventoDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.dto.UbicacionDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.services.EventoUbicacionService;

@RestController
@RequestMapping("/eventos")
public class EventoUbicacionController {
    
    @Autowired
	private EventoUbicacionService eventoUbicacionService;

	@Autowired
	private ModelMapper modelMapper;

	/**
	 * Remplaza la instancia de Ubicacion asociada a un evento.
	 *
	 * @param eventoId    Identificador del evento que se esta actualizando. Este debe
	 *                  ser una cadena de dígitos.
	 * @param editorial La ubicacion que se será del evento.
	 * @return JSON {@link BookDetailDTO} - El arreglo de eventos guardado en la
	 *         ubicacion.
	 */
	@PutMapping(value = "/{eventoId}/ubicacion")
	@ResponseStatus(code = HttpStatus.OK)
	public EventoDetailDTO replaceEditorial(@PathVariable("eventoId") Long eventoId, @RequestBody UbicacionDTO ubicacionDTO)
			throws EntityNotFoundException {
		EventoEntity eventoEntity = eventoUbicacionService.replaceUbicacion(eventoId, ubicacionDTO.getId());
		return modelMapper.map(eventoEntity, EventoDetailDTO.class);
	}

}