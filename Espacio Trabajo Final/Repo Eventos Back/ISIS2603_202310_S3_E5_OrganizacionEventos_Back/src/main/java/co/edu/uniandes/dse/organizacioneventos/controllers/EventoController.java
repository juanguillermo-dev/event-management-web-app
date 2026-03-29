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

import co.edu.uniandes.dse.organizacioneventos.dto.EventoDTO;
import co.edu.uniandes.dse.organizacioneventos.dto.EventoDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.EventoService;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @Autowired
    private ModelMapper modelMapper;
    
    /**
	 * Busca y devuelve todos los eventos que existen en la aplicacion.
	 *
	 * @return JSONArray {@link EventoDetailDTO} - Los eventos encontrados en la
	 *         aplicación. Si no hay ninguno retorna una lista vacía.
	 */
    @GetMapping
    @ResponseStatus(code = HttpStatus.OK)
    public List<EventoDetailDTO> findAllEventos() {
        List<EventoEntity> eventoEntities = eventoService.getEventos();
        return modelMapper.map(eventoEntities, new TypeToken<List<EventoDetailDTO>>() {
        }.getType());
    }

    /**
	 * Busca el evento con el id asociado recibido en la URL y lo devuelve.
	 *
	 * @param eventoId Identificador del evento que se esta buscando. Este debe ser una
	 *               cadena de dígitos.
	 * @return JSON {@link EventoDetailDTO} - El evento buscado
	 */
    @GetMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public EventoDetailDTO findOneEvento(@PathVariable("id") Long eventoId) throws EntityNotFoundException {
        EventoEntity eventoEntity = eventoService.getEvento(eventoId);
        return modelMapper.map(eventoEntity, EventoDetailDTO.class);
    }

    /**
	 * Crea un nuevo evento con la informacion que se recibe en el cuerpo de la
	 * petición y se regresa un objeto identico con un id auto-generado por la base
	 * de datos.
	 *
	 * @param eventoDTO {@link EventoDTO} - EL evento que se desea guardar.
	 * @return JSON {@link EventoDTO} - El evento guardado con el atributo id
	 *         autogenerado.
	 */
    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public EventoDTO createEvento(@RequestBody EventoDTO eventoDTO) throws IllegalOperationException, EntityNotFoundException {
        EventoEntity eventoEntity = eventoService.createEvento(modelMapper.map(eventoDTO, EventoEntity.class));
        return modelMapper.map(eventoEntity, EventoDTO.class);
    }

    /**
	 * Actualiza el evento con el id recibido en la URL con la información que se
	 * recibe en el cuerpo de la petición.
	 *
	 * @param eventoId Identificador del evento que se desea actualizar. Este debe ser
	 *               una cadena de dígitos.
	 * @param eventoDTO   {@link EventoDTO} El evento que se desea guardar.
	 * @return JSON {@link EventoDTO} - El evento guardada.
	 */
    @PutMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public EventoDTO updateEvento(@PathVariable("id") Long eventoId, @RequestBody EventoDTO eventoDTO) throws EntityNotFoundException, IllegalOperationException {
        EventoEntity eventoEntity = eventoService.updateEvento(eventoId, modelMapper.map(eventoDTO, EventoEntity.class));
        return modelMapper.map(eventoEntity, EventoDTO.class);
    }

    /**
	 * Borra el evento con el id asociado recibido en la URL.
	 *
	 * @param eventoId Identificador del evento que se desea borrar. Este debe ser una
	 *               cadena de dígitos.
	 */
    @DeleteMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteEvento(@PathVariable("id") Long eventoId) throws EntityNotFoundException, IllegalOperationException {
        eventoService.deleteEvento(eventoId);
    }
}
