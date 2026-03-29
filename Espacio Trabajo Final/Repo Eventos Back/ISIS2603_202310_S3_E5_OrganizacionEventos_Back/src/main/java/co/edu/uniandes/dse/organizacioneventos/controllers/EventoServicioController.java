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
import co.edu.uniandes.dse.organizacioneventos.services.EventoServicioService;

@RestController
@RequestMapping("/eventos")
public class EventoServicioController {

    @Autowired
    private EventoServicioService eventoServicioService;

    @Autowired
    private ModelMapper modelMapper;
    
    /**
	 * Asocia un Servicio existente con un evento existente
	 *
	 * @param servicioId El ID del servicio que se va a asociar
	 * @param eventoId   El ID del evento al cual se le va a asociar el servicio
	 * @return JSON {@link ServicioDetailDTO} - El servicio asociado.
	 */
    @PostMapping(value = "/{eventoId}/servicios/{servicioId}")
    @ResponseStatus(code = HttpStatus.OK)
    public ServicioDetailDTO addServicio(@PathVariable("servicioId") Long servicioId, @PathVariable("eventoId") Long eventoId)
            throws EntityNotFoundException {
        ServicioEntity servicioEntity = eventoServicioService.addServicio(eventoId, servicioId);
        return modelMapper.map(servicioEntity, ServicioDetailDTO.class);
    }

    /**
	 * Busca y devuelve el Servicio con el ID recibido en la URL, relativo a un evento.
	 *
	 * @param servicioId El ID del Servicio que se busca
	 * @param eventoId   El ID del evento del cual se busca el servicio
	 * @return {@link ServicioDetailDTO} - El servicio encontrado en el evento.
	 */
    @GetMapping(value = "/{eventoId}/servicios/{servicioId}")
    @ResponseStatus(code = HttpStatus.OK)
    public ServicioDetailDTO getServicio(@PathVariable("servicioId") Long servicioId, @PathVariable("eventoId") Long eventoId)
            throws EntityNotFoundException, IllegalOperationException {
        ServicioEntity servicioEntity = eventoServicioService.getServicio(eventoId, servicioId);
        return modelMapper.map(servicioEntity, ServicioDetailDTO.class);
    }

    /**
	 * Actualiza la lista de Servicios de un evento con la lista que se recibe en el
	 * cuerpo.
	 *
	 * @param eventoId  El ID del evento al cual se le va a asociar la lista de Servicios
	 * @param servicios JSONArray {@link ServicioDTO} - La lista de Servicios que se desea
	 *                guardar.
	 * @return JSONArray {@link ServicioDetailDTO} - La lista actualizada.
	 */
    @PutMapping(value = "/{eventoId}/servicios")
	@ResponseStatus(code = HttpStatus.OK)
	public List<ServicioDetailDTO> addServicios(@PathVariable("eventoId") Long eventoId, @RequestBody List<ServicioDTO> paquetes)
			throws EntityNotFoundException {
		List<ServicioEntity> entities = modelMapper.map(paquetes, new TypeToken<List<ServicioEntity>>() {}.getType());
		List<ServicioEntity> paquetesList = eventoServicioService.replaceServicios(eventoId, entities);
		return modelMapper.map(paquetesList, new TypeToken<List<ServicioEntity>>() {}.getType());
	}

    /**
	 * Busca y devuelve todos los servicios que existen en un evento.
	 *
	 * @param eventoId El ID del evento del cual se buscan los servicios
	 * @return JSONArray {@link AuthorDetailDTO} - Los servicios encontrados en el
	 *         libro. Si no hay ninguno retorna una lista vacía.
	 */   
    @GetMapping(value = "/{eventoId}/servicios")
    @ResponseStatus(code = HttpStatus.OK)
    public List<ServicioDetailDTO> getServicios(@PathVariable("eventoId") Long eventoId) throws EntityNotFoundException {
        List<ServicioEntity> serviciosList = eventoServicioService.getServicios(eventoId);
        return modelMapper.map(serviciosList, new TypeToken<List<ServicioDetailDTO>>() {}.getType());
    }

    /**
	 * Elimina la conexión entre el servicios y el evento recibidos en la URL.
	 *
	 * @param eventoId   El ID del servicios al cual se le va a desasociar el evento
	 * @param servicioId El ID del evento que se desasocia
	 */
    @DeleteMapping(value = "/{eventoId}/servicios/{servicioId}")
    @ResponseStatus(code = HttpStatus.OK)
    public void removeServicio(@PathVariable("servicioId") Long servicioId, @PathVariable("eventoId") Long eventoId)
            throws EntityNotFoundException, IllegalOperationException {
        eventoServicioService.removeServicio(eventoId, servicioId);
    }

}
