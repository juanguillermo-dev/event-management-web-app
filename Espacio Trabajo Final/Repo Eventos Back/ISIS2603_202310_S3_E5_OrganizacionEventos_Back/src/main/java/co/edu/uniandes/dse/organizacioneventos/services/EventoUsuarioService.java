package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UsuarioRepository;

@Slf4j
@Service

public class EventoUsuarioService {
    
    @Autowired
    EventoRepository eventoRepository; 

    @Autowired
    UsuarioRepository usuarioRepository;


    	/**
	 * Remplazar la editorial de un book.
	 *
	 * @param eventoId      id del evento que se quiere actualizar.
	 * @param usuariolId El id del usuario que se será del libro.
	 * @return el nuevo evento.
	 */

	@Transactional
	public EventoEntity replaceUsuario(Long eventoId, Long usuarioId) throws EntityNotFoundException {
		log.info("Inicia proceso de actualizar evento con id = {0}", eventoId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
		if (usuarioEntity.isEmpty())
			throw new EntityNotFoundException("Usuario not found");

		eventoEntity.get().setUsuario(usuarioEntity.get());
		log.info("Termina proceso de actualizar evento con id = {0}", eventoId);

		return eventoEntity.get();
	}

	/**
	 * Borrar un Evento de un usuario. Este metodo se utiliza para borrar la
	 * relacion de un evento.
	 *
	 * @param booksId El evento que se desea borrar del usuario.
	 */
	@Transactional
	public void removeUsuario(Long eventoId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar el Usuario del evento con id = {0}", eventoId);
        Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
        if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		Optional<UsuarioEntity> usuarioEntity = usuarioRepository
        .findById(eventoEntity.get().getUsuario().getId());
		usuarioEntity.ifPresent(usuario -> usuario.getEventos().remove(eventoEntity.get()));

		eventoEntity.get().setUsuario(null);
		log.info("Termina proceso de borrar el Usuario del evento con id = {0}", eventoId);
	}
}
