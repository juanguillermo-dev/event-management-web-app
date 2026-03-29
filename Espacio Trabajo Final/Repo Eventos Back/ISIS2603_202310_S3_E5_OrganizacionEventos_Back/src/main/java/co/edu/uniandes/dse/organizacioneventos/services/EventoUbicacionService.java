package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UbicacionRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EventoUbicacionService {
    
    @Autowired
    EventoRepository eventoRepository; 

    @Autowired
    UbicacionRepository ubicacionRepository;


    	/**
	 * Remplazar la editorial de un book.
	 *
	 * @param eventoId      id del evento que se quiere actualizar.
	 * @param usuariolId El id del usuario que se será del libro.
	 * @return el nuevo evento.
	 */

	@Transactional
	public EventoEntity replaceUbicacion(Long eventoId, Long ubicacionId) throws EntityNotFoundException {
		log.info("Inicia proceso de actualizar evento con id = {0}", eventoId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
		if (ubicacionEntity.isEmpty())
			throw new EntityNotFoundException("Ubicacion not found");

		eventoEntity.get().setUbicacion(ubicacionEntity.get());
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
	public void removeUbicacion(Long eventoId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar el Usuario del evento con id = {0}", eventoId);
        Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
        if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository
        .findById(eventoEntity.get().getUbicacion().getId());
		ubicacionEntity.ifPresent(ubicacion -> ubicacion.getEvento().remove(eventoEntity.get()));

		eventoEntity.get().setUbicacion(null);
		log.info("Termina proceso de borrar el Usuario del evento con id = {0}", eventoId);
	}
}
