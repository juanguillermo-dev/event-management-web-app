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

import co.edu.uniandes.dse.organizacioneventos.dto.PaqueteDTO;
import co.edu.uniandes.dse.organizacioneventos.dto.PaqueteDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.EventoPaqueteService;

@RestController
@RequestMapping("/eventos")
public class EventoPaqueteController {

    @Autowired
    private EventoPaqueteService eventoPaqueteService;

    @Autowired
    private ModelMapper modelMapper;
    
    /**
	 * Asocia un PAquete existente con un evento existente
	 *
	 * @param paqueteId El ID del paquete que se va a asociar
	 * @param eventoId   El ID del evento al cual se le va a asociar el autor
	 * @return JSON {@link PaqueteDetailDTO} - El servicio asociado.
	 */
    @PostMapping(value = "/{eventoId}/paquetes/{paqueteId}")
	@ResponseStatus(code = HttpStatus.OK)
	public PaqueteDetailDTO addPaquete(@PathVariable("paqueteId") Long paqueteId, @PathVariable("eventoId") Long eventoId)
			throws EntityNotFoundException {
		PaqueteEntity paqueteEntity = eventoPaqueteService.addPaquete(eventoId, paqueteId);
		return modelMapper.map(paqueteEntity, PaqueteDetailDTO.class);
	}
	/**
	 * Busca y devuelve el PAquete con el ID recibido en la URL, relativo a un evento.
	 *
	 * @param paqueteId El ID del PAquete que se busca
	 * @param eventoId   El ID del evento del cual se busca el paquete
	 * @return {@link PaqueteDetailDTO} - El paquete encontrado en el evento.
	 */
    @GetMapping(value = "/{eventoId}/paquetes/{paqueteId}")
    @ResponseStatus(code = HttpStatus.OK)
    public PaqueteDetailDTO getPaquete(@PathVariable("paqueteId") Long paqueteId, @PathVariable("eventoId") Long eventoId)
            throws EntityNotFoundException, IllegalOperationException {
        PaqueteEntity paqueteEntity = eventoPaqueteService.getPaquete(eventoId, paqueteId);
        return modelMapper.map(paqueteEntity, PaqueteDetailDTO.class);
    }
     /**
	 * Actualiza la lista de Paquetes de un evento con la lista que se recibe en el
	 * cuerpo.
	 *
	 * @param eventoId  El ID del evento al cual se le va a asociar la lista de Paquetes
	 * @param paquetes JSONArray {@link PaqueteDTO} - La lista de Paquetes que se desea
	 *                guardar.
	 * @return JSONArray {@link PaqueteDetailDTO} - La lista actualizada.
	 */
    @PutMapping(value = "/{eventoId}/paquetes")
	@ResponseStatus(code = HttpStatus.OK)
	public List<PaqueteDetailDTO> replacePaquetes(@PathVariable("eventoId") Long eventoId, @RequestBody List<PaqueteDTO> paquetes)
			throws EntityNotFoundException {
		List<PaqueteEntity> entities = modelMapper.map(paquetes, new TypeToken<List<PaqueteEntity>>() {
		}.getType());
		List<PaqueteEntity> paquetesList = eventoPaqueteService.replacePaquetes(eventoId, entities);
		return modelMapper.map(paquetesList, new TypeToken<List<PaqueteDetailDTO>>() {}.getType());
	}
    /**
	 * Busca y devuelve todos los paquetes que existen en un evento.
	 *
	 * @param eventoId El ID del evento del cual se buscan los paquetes
	 * @return JSONArray {@link AuthorDetailDTO} - Los paquetes encontrados en el
	 *         libro. Si no hay ninguno retorna una lista vacía.
	 */
    @GetMapping(value = "/{eventoId}/paquetes")
    @ResponseStatus(code = HttpStatus.OK)
    public List<PaqueteDetailDTO> getPaquetes(@PathVariable("eventoId") Long eventoId) throws EntityNotFoundException {
        List<PaqueteEntity> paquetes = eventoPaqueteService.getPaquetes(eventoId);
        return modelMapper.map(paquetes, new TypeToken<List<PaqueteDetailDTO>>() {}.getType());
    }


    @DeleteMapping(value = "/{eventoId}/paquetes/{paqueteId}")
    @ResponseStatus(code = HttpStatus.OK)
    public void removePaquete(@PathVariable("paqueteId") Long paqueteId, @PathVariable("eventoId") Long eventoId)
            throws EntityNotFoundException, IllegalOperationException {
        eventoPaqueteService.removePaquete(eventoId, paqueteId);
    }

    








    
}
