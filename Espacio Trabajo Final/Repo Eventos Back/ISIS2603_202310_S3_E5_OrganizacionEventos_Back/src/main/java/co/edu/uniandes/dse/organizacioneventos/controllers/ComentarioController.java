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

import co.edu.uniandes.dse.organizacioneventos.dto.ComentarioDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.ComentarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.ComentarioService;

@RestController
@RequestMapping("/proveedores")
public class ComentarioController {
    
    @Autowired
    private ComentarioService comentarioService;

    @Autowired
    private ModelMapper modelMapper;

    @PostMapping(value = "/{proveedorId}/comentarios")
	@ResponseStatus(code = HttpStatus.CREATED)
	public ComentarioDTO createComentario(@PathVariable("proveedorId") Long proveedorId, @RequestBody ComentarioDTO comentario)
			throws EntityNotFoundException, IllegalOperationException {
		ComentarioEntity comentarioEnity = modelMapper.map(comentario, ComentarioEntity.class);
        ComentarioEntity newComentario = comentarioService.createComentario(proveedorId, comentarioEnity);
		return modelMapper.map(newComentario, ComentarioDTO.class);
	}

    @GetMapping(value = "/{proveedorId}/comentarios")
	@ResponseStatus(code = HttpStatus.OK)
	public List<ComentarioDTO> getComentarios(@PathVariable("proveedorId") Long proveedorId) throws EntityNotFoundException {
		List<ComentarioEntity> comentario = comentarioService.getComentarios(proveedorId);
		return modelMapper.map(comentario, new TypeToken<List<ComentarioDTO>>() {
		}.getType());
	}


	/**
	 * Busca y devuelve el comentario con el ID recibido en la URL, relativa a un proveedor.
	 *
	 * @param proveedorId   El ID del proveedor del cual se buscan los comentario
	 * @param comentarioId El ID del comentario que se busca
	 * @return {@link ReviewDTO} - La comentario encontradas en el proveedor.
	 */
	@GetMapping(value = "/{proveedorId}/comentarios/{comentarioId}")
	@ResponseStatus(code = HttpStatus.OK)
	public ComentarioDTO getComentario(@PathVariable("proveedorId") Long proveedorId,
			@PathVariable("comentarioId") Long comentarioId) throws EntityNotFoundException {
		ComentarioEntity comentario = comentarioService.getComentario(proveedorId, comentarioId);
		return modelMapper.map(comentario, ComentarioDTO.class);
	}
	/**
	 * Actualiza unc omentario con la informacion que se recibe en el cuerpo de la
	 * petición y se regresa el objeto actualizado.
	 *
	 * @param proveedorId   El ID del proveedor del cual se guarda el comentario
	 * @param comentarioId El ID del comentario que se va a actualizar
	 * @param comentario   {@link ComentarioDTO} - El comentario que se desea guardar.
	 * @return JSON {@link ComentarioDTO} - El comentario actualizada.
	 */
	@PutMapping(value = "/{proveedorId}/comentarios/{comentarioId}")
	@ResponseStatus(code = HttpStatus.OK)
	public ComentarioDTO updateComentario(@PathVariable("proveedorId") Long proveedorId,
			@PathVariable("comentarioId") Long comentarioId, @RequestBody ComentarioDTO comentario)
			throws EntityNotFoundException, IllegalOperationException {
		ComentarioEntity comentarioEntity = modelMapper.map(comentario, ComentarioEntity.class);
		ComentarioEntity newComentario = comentarioService.updateComentario(proveedorId, comentarioId, comentarioEntity);
		return modelMapper.map(newComentario, ComentarioDTO.class);
	}
	/**
     * Borra el comentario con el id asociado recibido en la URL.
     *
     * @param proveedorId El ID del proveedor del cual se va a eliminar el comentario.
     * @param comentarioId El ID del comentario que se va a eliminar.
     * @throws BusinessLogicException {@link BusinessLogicExceptionMapper} -
     */
	@DeleteMapping(value = "/{proveedorId}/comentarios/{comentarioId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void deleteComentario(@PathVariable("proveedorId") Long proveedorId,
			@PathVariable("comentarioId") Long comentarioId) throws EntityNotFoundException, IllegalOperationException {
		comentarioService.deleteComentario(proveedorId, comentarioId);
	}
    
}