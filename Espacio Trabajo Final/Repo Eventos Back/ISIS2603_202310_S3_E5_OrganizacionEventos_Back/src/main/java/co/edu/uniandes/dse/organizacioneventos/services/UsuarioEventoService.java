package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;



@Slf4j
@Service
public class UsuarioEventoService {


    @Autowired
	private EventoRepository eventoRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	/**
	 * Agregar un book a la editorial
	 *
	 * @param eventoId      El id libro a guardar
	 * @param usuarioId El id de la editorial en la cual se va a guardar el libro.
	 * @return El libro creado.
	 * @throws EntityNotFoundException 
	 */
	
	@Transactional
	public EventoEntity addEvento(Long eventoId, Long usuarioId) throws EntityNotFoundException {
		log.info("Inicia proceso de agregarle un evento al usuario con id = {0}", usuarioId);
		
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if(eventoEntity.isEmpty())
			throw new EntityNotFoundException("EVENTO_NOT_FOUND");
		
		Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
		if(usuarioEntity.isEmpty())
			throw new EntityNotFoundException("USUARIO_NOT_FOUND");
		
		eventoEntity.get().setUsuario(usuarioEntity.get());
		log.info("Termina proceso de agregarle un evento al usuario con id = {0}", usuarioId);
		return eventoEntity.get();
	}

	/**
	 * Retorna todos los books asociados a una editorial
	 *
	 * @param usuarioId El ID de la editorial buscada
	 * @return La lista de libros de la editorial
	 * @throws EntityNotFoundException si la editorial no existe
	 */
	@Transactional
	public List<EventoEntity> getEventos(Long usuarioId) throws EntityNotFoundException {
		log.info("Inicia proceso de consultar los eventos asociados al usuario con id = {0}", usuarioId);
		Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
		if(usuarioEntity.isEmpty())
			throw new EntityNotFoundException("USUARIO_NOT_FOUND");
		
		return usuarioEntity.get().getEventos();
	}

	/**
	 * Retorna un book asociado a una editorial
	 *
	 * @param usuarioId El id de la editorial a buscar.
	 * @param eventoId      El id del libro a buscar
	 * @return El libro encontrado dentro de la editorial.
	 * @throws EntityNotFoundException Si el libro no se encuentra en la editorial
	 * @throws IllegalOperationException Si el libro no está asociado a la editorial
	 */
	@Transactional
	public EventoEntity getEvento(Long usuarioId, Long eventoId) throws EntityNotFoundException, IllegalOperationException {
		log.info("Inicia proceso de consultar el evento con id = {0} del usuario con id = " + usuarioId, eventoId);
		
		Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
		if(usuarioEntity.isEmpty())
			throw new EntityNotFoundException("USUARIO_NOT_FOUND");
		
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if(eventoEntity.isEmpty())
			throw new EntityNotFoundException("EVENTO_NOT_FOUND");
				
		log.info("Termina proceso de consultar el evento con id = {0} del usuario con id = " + usuarioId, eventoId);
		
		if(!usuarioEntity.get().getEventos().contains(eventoEntity.get()))
			throw new IllegalOperationException("The book is not associated to the editorial");
		
		return eventoEntity.get();
	}

	/**
	 * Remplazar books de una editorial
	 *
	 * @param eventos        Lista de libros que serán los de la editorial.
	 * @param usuarioId El id de la editorial que se quiere actualizar.
	 * @return La lista de libros actualizada.
	 * @throws EntityNotFoundException Si la editorial o un libro de la lista no se encuentran
	 */
	@Transactional
	public List<EventoEntity> replaceEventos(Long usuarioId, List<EventoEntity> eventos) throws EntityNotFoundException {
		log.info("Inicia proceso de actualizar al usuario con id = {0}", usuarioId);
		Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
		if(usuarioEntity.isEmpty())
			throw new EntityNotFoundException("USUARIO_NOT_FOUND");
		
		for(EventoEntity evento : eventos) {
			Optional<EventoEntity> e = eventoRepository.findById(evento.getId());
			if(e.isEmpty())
				throw new EntityNotFoundException("BEVENTO_NOT_FOUND");
			
			e.get().setUsuario(usuarioEntity.get());
		}		
		return eventos;
	}




    
}
